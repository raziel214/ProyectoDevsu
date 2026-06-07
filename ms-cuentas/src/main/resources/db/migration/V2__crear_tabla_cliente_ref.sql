-- ============================================================
-- V2 — Tabla de réplica de clientes (read-model / CQRS-lite)
-- Se sincroniza de forma asíncrona desde ms-clientes (eventos RabbitMQ).
-- La clave es cliente_id (la clave de negocio), no un id autogenerado.
-- ============================================================

CREATE TABLE cliente_ref (
    cliente_id     VARCHAR(50)  PRIMARY KEY,
    nombre         VARCHAR(120) NOT NULL,
    identificacion VARCHAR(20),
    estado         BOOLEAN      NOT NULL
);
