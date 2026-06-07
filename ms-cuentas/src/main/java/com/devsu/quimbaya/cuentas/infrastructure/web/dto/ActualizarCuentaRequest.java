package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;

/**
 * DTO de entrada para <b>actualizar</b> una cuenta (PUT /api/cuentas/{id}).
 *
 * <p>Solo expone los campos editables, según el contrato OpenAPI
 * ({@code CuentaUpdateRequest}). El número de cuenta, el cliente y los saldos
 * son inmutables vía este endpoint: el {@code saldoDisponible} solo cambia por
 * movimientos (F2) y el {@code numeroCuenta}/{@code clienteId} son identidad de
 * negocio. Así el contrato es honesto (no se ignoran campos en silencio).</p>
 */
public record ActualizarCuentaRequest(
        TipoCuenta tipoCuenta,
        Boolean estado
) {
}
