package com.devsu.quimbaya.cuentas.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Una línea del reporte "Estado de cuenta" (F4).
 *
 * <p>Read-model del dominio: combina datos de la cuenta, del movimiento y el
 * nombre del cliente (de la réplica). Cada línea corresponde a un movimiento.</p>
 */
public record LineaEstadoCuenta(
        LocalDateTime fecha,
        String cliente,
        String numeroCuenta,
        TipoCuenta tipo,
        BigDecimal saldoInicial,
        Boolean estado,
        BigDecimal movimiento,
        BigDecimal saldoDisponible
) {
}
