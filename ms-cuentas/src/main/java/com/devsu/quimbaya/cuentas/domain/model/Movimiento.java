package com.devsu.quimbaya.cuentas.domain.model;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad de dominio: un movimiento (transacción) sobre una cuenta.
 *
 * <p>POJO puro e inmutable (Hexagonal estricto). El {@code valor} lleva signo
 * (positivo = depósito, negativo = retiro) y {@code saldo} es el saldo
 * disponible resultante tras aplicar el movimiento (F2).</p>
 *
 * <p>Referencia a su cuenta por {@code cuentaId}. El dinero usa
 * {@link BigDecimal}.</p>
 */
@Getter
@Builder(toBuilder = true)
public class Movimiento {

    /** Identificador interno (clave primaria). */
    private final Long id;

    /** Fecha y hora del movimiento. */
    private final LocalDateTime fecha;

    /** Tipo (Depósito / Retiro), derivado del signo del valor. */
    private final TipoMovimiento tipoMovimiento;

    /** Monto del movimiento. Positivo = depósito, negativo = retiro. */
    private final BigDecimal valor;

    /** Saldo disponible resultante tras este movimiento. */
    private final BigDecimal saldo;

    /** Identificador de la cuenta a la que pertenece (referencia). */
    private final Long cuentaId;

    /**
     * Descripción / nota libre del movimiento. Es el ÚNICO campo editable
     * (metadata no financiera): el ledger es inmutable, así que {@code valor} y
     * {@code saldo} nunca cambian tras registrarse. Corregir un monto se hace
     * con un movimiento de reversa, no editando este.
     */
    private final String descripcion;
}
