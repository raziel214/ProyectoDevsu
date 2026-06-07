package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * DTO de entrada del API para crear/actualizar una cuenta.
 */
public record CuentaRequest(

        @NotBlank(message = "el número de cuenta es obligatorio")
        @Size(max = 20)
        String numeroCuenta,

        @NotNull(message = "el tipo de cuenta es obligatorio")
        TipoCuenta tipoCuenta,

        @NotNull(message = "el saldo inicial es obligatorio")
        @PositiveOrZero(message = "el saldo inicial no puede ser negativo")
        BigDecimal saldoInicial,

        @NotNull(message = "el estado es obligatorio")
        Boolean estado,

        @NotBlank(message = "el clienteId es obligatorio")
        @Size(max = 50)
        String clienteId
) {
}
