package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import com.devsu.quimbaya.cuentas.domain.model.TipoMovimiento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida para un movimiento. Incluye el saldo resultante.
 */
public record MovimientoResponse(
        Long id,
        LocalDateTime fecha,
        TipoMovimiento tipoMovimiento,
        BigDecimal valor,
        BigDecimal saldo,
        Long cuentaId,
        String descripcion
) {
}
