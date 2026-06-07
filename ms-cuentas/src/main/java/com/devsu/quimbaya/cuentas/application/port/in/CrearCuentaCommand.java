package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;

import java.math.BigDecimal;

/**
 * Datos de entrada para crear una cuenta (caso de uso {@link CrearCuentaUseCase}).
 *
 * <p>Record inmutable que desacopla el caso de uso del mundo HTTP. No incluye
 * {@code id} (lo asigna la BD) ni {@code saldoDisponible} (al crear, arranca
 * igual al saldo inicial).</p>
 */
public record CrearCuentaCommand(
        String numeroCuenta,
        TipoCuenta tipoCuenta,
        BigDecimal saldoInicial,
        Boolean estado,
        String clienteId
) {
}
