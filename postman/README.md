# Colección Postman — Proyecto Devsu

Pruebas de los endpoints de **ms-clientes** y **ms-cuentas**, reproduciendo el
flujo completo del enunciado.

| Archivo | Contenido |
|---------|-----------|
| [`Devsu.postman_collection.json`](Devsu.postman_collection.json) | La colección (requests organizados por flujo) |

## ▶️ Cómo usarla

### 1. Importar
En Postman: **Import** → arrastra `Devsu.postman_collection.json`.

### 2. Completar el `clientSecret`
La colección trae sus variables en la pestaña **Variables** (no necesitas un
*environment* aparte). Completa una sola:

| Variable | Valor |
|----------|-------|
| `clientSecret` | Keycloak → Clients → **ms-clientes** → Credentials → *Client secret* |

> El resto ya viene listo: `baseUrlClientes` (8085), `baseUrlCuentas` (8086),
> `keycloakUrl` (8081), `realm` (`internos-dev`), `clientId` (`ms-clientes`).

### 3. Ejecutar en orden
Corre las carpetas **de arriba a abajo**:

| Carpeta | Qué hace |
|---------|----------|
| **0. Auth** | Obtiene el JWT y lo **guarda solo** en la variable `token` (script de test) |
| **1. Clientes (F1)** | Crea los 3 clientes del enunciado + CRUD |
| **2. Cuentas (F1)** | Crea las 5 cuentas del enunciado + CRU |
| **3. Movimientos (F2/F3)** | Los 4 movimientos + un caso de **422 "Saldo no disponible"** |
| **4. Reporte (F4)** | Estado de cuenta por rango de fechas y cliente |

> El token se inyecta automáticamente en todas las peticiones (auth heredada
> tipo *Bearer* a nivel de colección). Si expira (~5 min), vuelve a correr
> **0. Auth → Obtener Token**.

## 💡 Notas

- Los **ids** de `GET/PUT/DELETE por id` usan `/1` como ejemplo; ajústalos según
  los ids que devuelva tu base (son autogenerados).
- El **reporte (F4)** filtra por fecha: usa un rango que incluya la **fecha de los
  movimientos** (se registran con la fecha/hora actual).
- Puedes correr toda la colección de un golpe con el **Collection Runner**.

## 🔒 Seguridad

El `clientSecret` **no se versiona con un valor real** (placeholder). Es una
credencial de **desarrollo** del realm de la prueba; en un entorno real iría en
un gestor de secretos (Vault), nunca en el repositorio.
