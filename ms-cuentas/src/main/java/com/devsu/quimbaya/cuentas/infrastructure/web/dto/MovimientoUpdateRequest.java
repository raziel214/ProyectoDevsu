package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * DTO de entrada para actualizar un movimiento (F1 "CRU"). Solo el nuevo valor.
 */
public record MovimientoUpdateRequest(

        @NotNull(message = "el valor es obligatorio")
        BigDecimal valor
) {
}
