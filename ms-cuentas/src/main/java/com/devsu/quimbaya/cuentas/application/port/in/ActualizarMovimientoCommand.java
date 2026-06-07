package com.devsu.quimbaya.cuentas.application.port.in;

import java.math.BigDecimal;

/**
 * Datos de entrada para actualizar un movimiento
 * ({@link ActualizarMovimientoUseCase}, F1 "CRU").
 *
 * <p>Permite corregir el {@code valor} del movimiento. Al actualizarlo, el saldo
 * de la cuenta se ajusta por la diferencia respecto al valor anterior.</p>
 */
public record ActualizarMovimientoCommand(
        BigDecimal valor
) {
}
