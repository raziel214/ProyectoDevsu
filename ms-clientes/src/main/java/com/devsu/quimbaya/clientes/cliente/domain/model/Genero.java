package com.devsu.quimbaya.clientes.cliente.domain.model;

/**
 * Género de una {@link Persona}.
 *
 * <p>Value object del dominio: un conjunto cerrado de valores válidos.
 * Usar un enum en lugar de un {@code String} evita valores mágicos e
 * inválidos y aporta tipado fuerte.</p>
 */
public enum Genero {
    MASCULINO,
    FEMENINO,
    OTRO
}
