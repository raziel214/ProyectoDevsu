package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * DTO de entrada para registrar un movimiento (F2/F3).
 * El valor lleva signo: positivo = depósito, negativo = retiro.
 */
public record MovimientoRequest(

        @NotBlank(message = "el número de cuenta es obligatorio")
        String numeroCuenta,

        @NotNull(message = "el valor es obligatorio")
        BigDecimal valor,

        @Size(max = 255, message = "la descripción no puede superar 255 caracteres")
        String descripcion
) {
}
