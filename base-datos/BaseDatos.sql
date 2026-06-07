-- ============================================================
-- BaseDatos.sql — Proyecto Devsu (prueba técnica)
-- Script consolidado del esquema de las DOS bases de datos
-- (patrón database-per-service: una BD por microservicio).
--
-- NOTA: las migraciones Flyway de cada microservicio son la FUENTE DE VERDAD
-- del esquema. Este script es un snapshot consolidado para la entrega y para
-- crear las BDs manualmente si se desea. Ver README.md de esta carpeta.
--
-- Ejecutar como superusuario:
--   psql -U postgres -f BaseDatos.sql
-- ============================================================

-- ---------- (Opcional) Rol de aplicación ----------
-- Si se desea un usuario dedicado (en lugar del superusuario):
-- CREATE ROLE devsu WITH LOGIN PASSWORD 'Devsu.Db.2026';

-- ---------- Bases de datos (una por microservicio) ----------
CREATE DATABASE devsu_clientes;
CREATE DATABASE devsu_cuentas;
-- Si se creó el rol devsu, asignarle la propiedad:
-- ALTER DATABASE devsu_clientes OWNER TO devsu;
-- ALTER DATABASE devsu_cuentas  OWNER TO devsu;


-- ============================================================
-- BD: devsu_clientes   (microservicio ms-clientes)
-- Equivale a la migración Flyway: V1__crear_tabla_cliente.sql
-- ============================================================
\connect devsu_clientes

-- Persona es @MappedSuperclass (no es tabla); sus columnas viven aquí.
-- Cliente es la única entidad concreta -> una sola tabla "cliente".
CREATE TABLE cliente (
    id              BIGSERIAL    PRIMARY KEY,   -- PK (de Persona)
    nombre          VARCHAR(120) NOT NULL,
    genero          VARCHAR(20),
    edad            INTEGER,
    identificacion  VARCHAR(20)  NOT NULL,
    direccion       VARCHAR(200),
    telefono        VARCHAR(20),
    cliente_id      VARCHAR(50)  NOT NULL,      -- clave única de negocio (de Cliente)
    contrasena      VARCHAR(255) NOT NULL,      -- hasheada con BCrypt
    estado          BOOLEAN      NOT NULL,
    CONSTRAINT uk_cliente_identificacion UNIQUE (identificacion),
    CONSTRAINT uk_cliente_cliente_id     UNIQUE (cliente_id)
);


-- ============================================================
-- BD: devsu_cuentas   (microservicio ms-cuentas)
-- Equivale a las migraciones Flyway:
--   V1__crear_tablas_cuenta_movimiento.sql
--   V2__crear_tabla_cliente_ref.sql
-- ============================================================
\connect devsu_cuentas

CREATE TABLE cuenta (
    id               BIGSERIAL     PRIMARY KEY,
    numero_cuenta    VARCHAR(20)   NOT NULL,
    tipo_cuenta      VARCHAR(20)   NOT NULL,    -- AHORRO / CORRIENTE
    saldo_inicial    NUMERIC(19,2) NOT NULL,
    saldo_disponible NUMERIC(19,2) NOT NULL,
    estado           BOOLEAN       NOT NULL,
    cliente_id       VARCHAR(50)   NOT NULL,    -- referencia al cliente (otro microservicio)
    CONSTRAINT uk_cuenta_numero UNIQUE (numero_cuenta)
);

CREATE TABLE movimiento (
    id               BIGSERIAL     PRIMARY KEY,
    fecha            TIMESTAMP     NOT NULL,
    tipo_movimiento  VARCHAR(20)   NOT NULL,    -- DEPOSITO / RETIRO
    valor            NUMERIC(19,2) NOT NULL,    -- con signo (+ depósito, - retiro)
    saldo            NUMERIC(19,2) NOT NULL,    -- saldo resultante tras el movimiento
    cuenta_id        BIGINT        NOT NULL,
    CONSTRAINT fk_movimiento_cuenta FOREIGN KEY (cuenta_id) REFERENCES cuenta (id)
);

CREATE INDEX idx_movimiento_cuenta ON movimiento (cuenta_id);

-- Réplica de cliente (read-model / CQRS-lite). Se sincroniza de forma
-- asíncrona desde ms-clientes vía eventos RabbitMQ. La usa el reporte (F4).
CREATE TABLE cliente_ref (
    cliente_id     VARCHAR(50)  PRIMARY KEY,    -- clave de negocio (no autogenerada)
    nombre         VARCHAR(120) NOT NULL,
    identificacion VARCHAR(20),
    estado         BOOLEAN      NOT NULL
);
