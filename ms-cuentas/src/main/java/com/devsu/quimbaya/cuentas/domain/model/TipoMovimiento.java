package com.devsu.quimbaya.cuentas.domain.model;

import java.math.BigDecimal;

/**
 * Tipo de movimiento sobre una cuenta.
 *
 * <p>Value object del dominio. Se deriva del signo del valor: positivo es un
 * depósito, negativo un retiro (F2).</p>
 */
public enum TipoMovimiento {
    DEPOSITO,
    RETIRO;

    /**
     * Factory: determina el tipo de movimiento a partir del valor.
     *
     * @param valor monto del movimiento (positivo = depósito, negativo = retiro)
     * @return {@link #DEPOSITO} si {@code valor >= 0}, de lo contrario {@link #RETIRO}
     */
    public static TipoMovimiento desde(BigDecimal valor) {
        return valor.signum() >= 0 ? DEPOSITO : RETIRO;
    }
}
