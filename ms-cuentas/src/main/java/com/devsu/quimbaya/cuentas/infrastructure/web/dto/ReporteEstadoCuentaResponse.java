package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * Fila del reporte "Estado de cuenta" (F4).
 *
 * <p>Las claves JSON respetan exactamente el ejemplo del enunciado
 * (capitalizadas y con espacios), mediante {@code @JsonProperty}.</p>
 */
public record ReporteEstadoCuentaResponse(

        @JsonProperty("Fecha")
        String fecha,

        @JsonProperty("Cliente")
        String cliente,

        @JsonProperty("Numero Cuenta")
        String numeroCuenta,

        @JsonProperty("Tipo")
        TipoCuenta tipo,

        @JsonProperty("Saldo Inicial")
        BigDecimal saldoInicial,

        @JsonProperty("Estado")
        Boolean estado,

        @JsonProperty("Movimiento")
        BigDecimal movimiento,

        @JsonProperty("Saldo Disponible")
        BigDecimal saldoDisponible
) {
}
