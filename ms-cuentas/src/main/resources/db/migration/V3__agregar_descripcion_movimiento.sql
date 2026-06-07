-- F1 (CRU de Movimiento): el ledger es inmutable (valor/saldo no se editan).
-- El único campo editable de un movimiento es esta descripción (metadata).
ALTER TABLE movimiento ADD COLUMN descripcion VARCHAR(255);
