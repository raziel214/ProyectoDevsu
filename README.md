# Proyecto Devsu — Microservicios de Clientes y Cuentas

Solución a la prueba técnica **Devsu** (Arquitectura de Microservicios): dos
microservicios Spring Boot que se comunican de forma **asíncrona** y resuelven la
gestión de Clientes, Cuentas y Movimientos de un dominio bancario.

| Microservicio | Puerto | Responsabilidad | Swagger UI |
|---------------|:------:|-----------------|------------|
| **ms-clientes** | `8085` | CRUD de Cliente (hereda de Persona). Publica eventos. | http://localhost:8085/swagger-ui.html |
| **ms-cuentas** | `8086` | CRU de Cuenta y Movimiento, saldos, reporte. Consume eventos. | http://localhost:8086/swagger-ui.html |

---

## ✅ Funcionalidades

| # | Requisito | Estado |
|---|-----------|:------:|
| **F1** | CRUD de Cliente; CRU de Cuenta y Movimiento (`/clientes`, `/cuentas`, `/movimientos`) | ✅ |
| **F2** | Registro de movimientos (valor con signo) y actualización de saldo | ✅ |
| **F3** | Validación de saldo → `"Saldo no disponible"` (HTTP 422) | ✅ |
| **F4** | Reporte "Estado de cuenta" por rango de fechas y cliente (`/reportes`, JSON) | ✅ |
| **F5** | Prueba unitaria de la entidad de dominio Cliente | ✅ |
| **F6** | Prueba de integración (Testcontainers) | ✅ |
| **F7** | Despliegue en contenedores (Docker) | ✅ |
| **Extra** | Seguridad JWT (Keycloak), secretos (Vault), Flyway, Karate E2E | ✅ |

---

## 🏛️ Arquitectura

- **Arquitectura Hexagonal** (Puertos y Adaptadores): dominio puro aislado de la
  infraestructura. Dependencias hacia adentro (DIP).
- **Database-per-service**: cada microservicio es dueño de su propia BD; nadie
  consulta la BD del otro.
- **Comunicación asíncrona** vía **RabbitMQ**: ms-clientes publica eventos
  (`ClienteCreado/Actualizado/Eliminado`); ms-cuentas mantiene una **réplica
  local** (`cliente_ref`, CQRS-lite) que usa el reporte F4.

```
                 evento ClienteEvent (RabbitMQ)
   ms-clientes  ───────────────────────────────►  ms-cuentas
  (devsu_clientes)                                (devsu_cuentas)
   CRUD Cliente                                    CRU Cuenta/Movimiento
   publica eventos                                 réplica cliente_ref → reporte F4
```

> 📘 El **porqué** de cada decisión está documentado en
> [`best-practices/`](best-practices/) — ver sección [Buenas prácticas](#-buenas-prácticas).
>
> 📐 Los **diagramas C4** (arquitectura productiva: Contexto → Contenedores →
> Componentes) están en [`docs/diagramas/`](docs/diagramas/).

---

## 🧰 Stack tecnológico

- **Java 17**, **Spring Boot 3.5.14**, **Maven**
- Spring Web, Data JPA, Validation, **Security (OAuth2 Resource Server)**, AMQP
- **PostgreSQL** + **Flyway** (migraciones versionadas)
- **RabbitMQ** (mensajería asíncrona)
- **Keycloak** (OIDC/JWT) · **Vault** (secretos)
- **springdoc-openapi** (Swagger UI)
- Pruebas: **JUnit 5**, **Mockito**, **Testcontainers**, **Karate** (E2E)
- **Docker** / Docker Compose

---

## 📂 Estructura del repositorio

```
ProyectoDevsu/
├── ms-clientes/                # Microservicio de Clientes (CRUD + publica eventos)
├── ms-cuentas/                 # Microservicio de Cuentas/Movimientos (+ reporte F4)
├── contracts/                  # Contratos OpenAPI (API-first) + evento async
├── base-datos/                 # BaseDatos.sql (esquema) + doc de migraciones
├── infra/                      # Docker Compose de Postgres, RabbitMQ, Keycloak, Vault
├── best-practices/             # Principios y decisiones de diseño (el "porqué")
├── docs/diagramas/             # Diagramas de arquitectura C4 (Contexto/Contenedores/Componentes)
└── README.md                   # (este archivo)
```

---

## 🔧 Requisitos previos

- **Docker Desktop** / Docker Engine con Compose v2.20+
- **Java 17** y Maven (solo si vas a ejecutar fuera de Docker; cada micro trae `mvnw`)
- Puertos libres: `8085`, `8086` (micros); `5432`, `5672/15672`, `8081`, `8200` (infra)

---

##  Despliegue paso a paso

El despliegue tiene **dos fases**: (1) la infraestructura y (2) los microservicios.

### Fase 1 — Levantar la infraestructura

Postgres, RabbitMQ, Keycloak y Vault. El detalle completo (incluida la siembra de
secretos en Vault y el realm de Keycloak) está en
**[`infra/README.md`](infra/README.md)**. Resumen:

```bash
# 1. Red compartida (una sola vez)
docker network create devsu_network

# 2. Levantar toda la infra desde la carpeta infra/
cd infra
docker compose up -d

# 3. Sembrar los secretos de BD en Vault (una vez)
docker exec -e VAULT_TOKEN=devsu-root-token devsu_vault \
  sh -c "$(cat vault/seed-secrets.sh)"
```

Espera a que los contenedores estén `healthy`:
```bash
docker compose ps
```

> Las bases `devsu_clientes` y `devsu_cuentas` se crean automáticamente. El
> **esquema** lo aplica **Flyway** al arrancar cada microservicio (no hace falta
> correr `BaseDatos.sql` a mano — ver [`base-datos/`](base-datos/)).

### Fase 2 — Levantar los microservicios

**Opción A — Docker (recomendada para la entrega, F7):**
```bash
# desde la raíz del repo
docker compose -f ms-clientes/docker-compose.yml up -d --build
docker compose -f ms-cuentas/docker-compose.yml up -d --build
```

**Opción B — Local con Maven (desarrollo):**
```bash
# en cada microservicio (requiere la infra de la Fase 1 arriba)
cd ms-clientes && ./mvnw spring-boot:run
cd ms-cuentas  && ./mvnw spring-boot:run
```

> La contraseña de Vault se pasa por la variable de entorno
> `VAULT_USERPASS_PASSWORD` (nunca se commitea). En desarrollo, valor por defecto
> documentado en [`infra/README.md`](infra/README.md).

### Verificar que están arriba
```bash
curl http://localhost:8085/actuator/health   # ms-clientes → {"status":"UP"}
curl http://localhost:8086/actuator/health   # ms-cuentas  → {"status":"UP"}
```

---

## 🔐 Consumir la API (con token JWT)

Todos los endpoints (salvo `/actuator` y Swagger) requieren un **Bearer token**
de Keycloak (realm `internos-dev`).

### 1. Obtener un token
```bash
curl -X POST 'http://localhost:8081/realms/internos-dev/protocol/openid-connect/token' \
  -d 'grant_type=client_credentials' \
  -d 'client_id=ms-clientes' \
  -d 'client_secret=<CLIENT_SECRET>'   # Keycloak → Clients → ms-clientes → Credentials
```

### 2. Usarlo
- **En Swagger UI**: botón **Authorize** → pega el token.
- **En curl**: cabecera `-H 'Authorization: Bearer <TOKEN>'`.

> El token dura ~5 min; si expira, los endpoints responden **401** con el
> `ErrorResponse` estándar (`{ "status": 401, "message": "Token ... expirado" }`).

---

## 🧪 Pruebas

```bash
cd ms-clientes && ./mvnw test     # unitarias (F5) + integración (F6) + Karate E2E
cd ms-cuentas  && ./mvnw test     # unitarias + integración + contrato JSON
```

- **Unitarias** (JUnit + Mockito): dominio y servicios (F2/F3 saldo).
- **Integración** (Testcontainers): levanta un Postgres real efímero.
- **Karate** (ms-clientes): pruebas E2E del API en Gherkin.

---

## 📦 Entregables y documentación

| Artefacto | Ubicación |
|-----------|-----------|
| **Esquema de BD** (`BaseDatos.sql`) | [`base-datos/`](base-datos/) |
| **Contratos OpenAPI** (API-first) | [`contracts/`](contracts/) |
| **Colección Postman** | [`postman/`](postman/) — flujo Token → Clientes → Cuentas → Movimientos → Reporte |
| **Documentación de decisiones** | [`best-practices/`](best-practices/) |
| **Infraestructura** | [`infra/`](infra/) |

---

## 📘 Buenas prácticas

El **porqué** de cada decisión de arquitectura y diseño está documentado en
[`best-practices/`](best-practices/):

| Documento | Tema |
|-----------|------|
| [01-api-first.md](best-practices/01-api-first.md) | **API First** — contrato antes que código; selección de verbos REST |
| [02-conventional-commits.md](best-practices/02-conventional-commits.md) | **Conventional Commits** |
| [03-git-flow.md](best-practices/03-git-flow.md) | **Git Flow** — modelo de ramas |
| [04-patrones-diseno.md](best-practices/04-patrones-diseno.md) | **Patrones de diseño** aplicados (y cuáles NO se fuerzan) |
| [05-database-per-service-consistencia.md](best-practices/05-database-per-service-consistencia.md) | **DB-per-Service** + consistencia eventual |

Principios transversales: **Clean Architecture**, **SOLID**, **12-Factor**,
**DRY/KISS/YAGNI**, ledger inmutable en movimientos.

---

## 📄 Licencia

Distribuido bajo licencia **MIT**. Ver [`LICENSE`](LICENSE).

## 👤 Autor

**John Fredy Quimbaya** — Prueba técnica Devsu.
