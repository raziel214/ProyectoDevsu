package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.Movimiento;

/**
 * Caso de uso: actualizar un movimiento (F1 "CRU").
 *
 * <p>Corrige el valor del movimiento y ajusta el saldo de la cuenta por la
 * diferencia. Operación poco habitual en banca (los movimientos suelen ser
 * inmutables); se incluye para cumplir el CRU del enunciado.</p>
 */
public interface ActualizarMovimientoUseCase {

    /** Actualiza el movimiento identificado por {@code id}. */
    Movimiento actualizar(Long id, ActualizarMovimientoCommand command);
}
