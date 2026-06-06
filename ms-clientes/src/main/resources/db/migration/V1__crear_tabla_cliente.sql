-- ============================================================
-- V1 — Schema inicial del microservicio de Clientes
-- Tabla 'cliente': incluye los datos de Persona (clase base
-- @MappedSuperclass) y los propios de Cliente, en una sola tabla.
-- ============================================================

CREATE TABLE cliente (
    id              BIGSERIAL    PRIMARY KEY,
    nombre          VARCHAR(120) NOT NULL,
    genero          VARCHAR(20),
    edad            INTEGER,
    identificacion  VARCHAR(20)  NOT NULL,
    direccion       VARCHAR(200),
    telefono        VARCHAR(20),
    cliente_id      VARCHAR(50)  NOT NULL,
    contrasena      VARCHAR(255) NOT NULL,
    estado          BOOLEAN      NOT NULL,
    CONSTRAINT uk_cliente_identificacion UNIQUE (identificacion),
    CONSTRAINT uk_cliente_cliente_id     UNIQUE (cliente_id)
);
