package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;

import java.math.BigDecimal;

/**
 * DTO de salida del API para una cuenta. Incluye el saldo disponible actual.
 */
public record CuentaResponse(
        Long id,
        String numeroCuenta,
        TipoCuenta tipoCuenta,
        BigDecimal saldoInicial,
        BigDecimal saldoDisponible,
        Boolean estado,
        String clienteId
) {
}
