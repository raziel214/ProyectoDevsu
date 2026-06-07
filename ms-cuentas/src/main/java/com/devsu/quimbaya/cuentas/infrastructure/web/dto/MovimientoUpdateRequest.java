package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para actualizar un movimiento (F1 "CRU").
 *
 * <p>Solo permite editar la {@code descripcion} (metadata). El monto y el saldo
 * son inmutables: el ledger no se reescribe.</p>
 */
public record MovimientoUpdateRequest(

        @NotBlank(message = "la descripción es obligatoria")
        @Size(max = 255)
        String descripcion
) {
}
