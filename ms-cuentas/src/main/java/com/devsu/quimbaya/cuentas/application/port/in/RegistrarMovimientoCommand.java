package com.devsu.quimbaya.cuentas.application.port.in;

import java.math.BigDecimal;

/**
 * Datos de entrada para registrar un movimiento
 * ({@link RegistrarMovimientoUseCase}, F2/F3).
 *
 * <p>Se indica la cuenta por su número y el valor con signo (positivo =
 * depósito, negativo = retiro). El tipo de movimiento y el nuevo saldo los
 * deriva/calcula la aplicación. La {@code descripcion} es opcional (metadata).</p>
 */
public record RegistrarMovimientoCommand(
        String numeroCuenta,
        BigDecimal valor,
        String descripcion
) {
}
