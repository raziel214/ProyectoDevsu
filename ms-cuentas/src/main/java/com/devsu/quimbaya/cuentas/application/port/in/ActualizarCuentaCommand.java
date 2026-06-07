package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;

/**
 * Datos de entrada para actualizar una cuenta ({@link ActualizarCuentaUseCase}).
 *
 * <p>Incluye solo los campos modificables. No se cambian {@code numeroCuenta}
 * (clave de negocio), {@code saldoInicial} (apertura) ni {@code clienteId}
 * (dueño); la cuenta se ubica por su {@code id}.</p>
 */
public record ActualizarCuentaCommand(
        TipoCuenta tipoCuenta,
        Boolean estado
) {
}
