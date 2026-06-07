package com.devsu.quimbaya.cuentas.application.port.in;

/**
 * Datos de entrada para actualizar un movimiento
 * ({@link ActualizarMovimientoUseCase}, F1 "CRU").
 *
 * <p>El ledger es inmutable: {@code valor}, {@code saldo}, {@code fecha} y
 * {@code tipoMovimiento} NO se pueden cambiar. Solo se edita la
 * {@code descripcion} (metadata no financiera). Para corregir un monto se
 * registra un movimiento de reversa.</p>
 */
public record ActualizarMovimientoCommand(
        String descripcion
) {
}
