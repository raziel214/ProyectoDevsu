package com.devsu.quimbaya.cuentas.domain.model;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

/**
 * Entidad de dominio: una cuenta bancaria.
 *
 * <p>POJO puro, sin dependencias de frameworks (Hexagonal estricto). Inmutable:
 * campos {@code final}, sin setters; se construye con {@code @Builder} y los
 * cambios (p. ej. actualizar el saldo) se modelan reconstruyendo la entidad
 * con {@code toBuilder()}.</p>
 *
 * <p>El dinero se modela con {@link BigDecimal} (nunca {@code double}) para
 * evitar errores de redondeo en valores monetarios.</p>
 */
@Getter
@Builder(toBuilder = true)
public class Cuenta {

    /** Identificador interno (clave primaria). */
    private final Long id;

    /** Número de cuenta. Clave única de negocio. */
    private final String numeroCuenta;

    /** Tipo de cuenta (Ahorro / Corriente). */
    private final TipoCuenta tipoCuenta;

    /** Saldo inicial (de apertura). No cambia. */
    private final BigDecimal saldoInicial;

    /** Saldo disponible actual (se actualiza con cada movimiento). */
    private final BigDecimal saldoDisponible;

    /** Estado de la cuenta (activa/inactiva). */
    private final Boolean estado;

    /** clienteId dueño de la cuenta (referencia al microservicio de Clientes). */
    private final String clienteId;
}
