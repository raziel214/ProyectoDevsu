package com.devsu.quimbaya.cuentas.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Prueba unitaria del factory de dominio {@link TipoMovimiento#desde(BigDecimal)}.
 */
class TipoMovimientoTest {

    @Test
    @DisplayName("valor positivo → DEPOSITO")
    void valorPositivoEsDeposito() {
        assertEquals(TipoMovimiento.DEPOSITO, TipoMovimiento.desde(new BigDecimal("500")));
    }

    @Test
    @DisplayName("valor negativo → RETIRO")
    void valorNegativoEsRetiro() {
        assertEquals(TipoMovimiento.RETIRO, TipoMovimiento.desde(new BigDecimal("-500")));
    }

    @Test
    @DisplayName("valor cero → DEPOSITO")
    void valorCeroEsDeposito() {
        assertEquals(TipoMovimiento.DEPOSITO, TipoMovimiento.desde(BigDecimal.ZERO));
    }
}
