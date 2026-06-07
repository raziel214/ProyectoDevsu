-- ============================================================
-- V1 — Schema inicial del microservicio de Cuentas
-- Tablas: cuenta y movimiento (movimiento referencia a cuenta por FK).
-- ============================================================

CREATE TABLE cuenta (
    id               BIGSERIAL     PRIMARY KEY,
    numero_cuenta    VARCHAR(20)   NOT NULL,
    tipo_cuenta      VARCHAR(20)   NOT NULL,
    saldo_inicial    NUMERIC(19,2) NOT NULL,
    saldo_disponible NUMERIC(19,2) NOT NULL,
    estado           BOOLEAN       NOT NULL,
    cliente_id       VARCHAR(50)   NOT NULL,
    CONSTRAINT uk_cuenta_numero UNIQUE (numero_cuenta)
);

CREATE TABLE movimiento (
    id               BIGSERIAL     PRIMARY KEY,
    fecha            TIMESTAMP     NOT NULL,
    tipo_movimiento  VARCHAR(20)   NOT NULL,
    valor            NUMERIC(19,2) NOT NULL,
    saldo            NUMERIC(19,2) NOT NULL,
    cuenta_id        BIGINT        NOT NULL,
    CONSTRAINT fk_movimiento_cuenta FOREIGN KEY (cuenta_id) REFERENCES cuenta (id)
);

-- Índice para acelerar las consultas de movimientos por cuenta (reporte F4).
CREATE INDEX idx_movimiento_cuenta ON movimiento (cuenta_id);
