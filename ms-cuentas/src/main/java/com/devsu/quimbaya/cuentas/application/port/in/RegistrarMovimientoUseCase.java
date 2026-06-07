package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.Movimiento;

/**
 * Caso de uso: registrar un movimiento (F2/F3).
 *
 * <p>Aplica el valor sobre la cuenta, actualiza su saldo disponible y guarda el
 * registro. Si un retiro deja el saldo en negativo, lanza
 * {@code SaldoNoDisponibleException} (F3).</p>
 */
public interface RegistrarMovimientoUseCase {

    /** Registra el movimiento y devuelve el resultado (con su saldo). */
    Movimiento registrar(RegistrarMovimientoCommand command);
}
