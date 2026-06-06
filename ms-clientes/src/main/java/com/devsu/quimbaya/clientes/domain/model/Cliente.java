package com.devsu.quimbaya.clientes.domain.model;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

/**
 * Agregado raíz del dominio: un Cliente.
 *
 * <p>Hereda de {@link Persona} los datos personales (nombre, género, edad,
 * identificación, dirección, teléfono y el id/clave primaria) y añade los
 * atributos propios del cliente.</p>
 *
 * <p>Es la <b>única entidad concreta</b> de este microservicio: sobre ella
 * operan los casos de uso (CRUD, F1). {@code Persona} es solo su base abstracta.</p>
 *
 * <p>Mantiene la pureza hexagonal (POJO sin JPA/Spring) y la inmutabilidad
 * (campos {@code final}, sin setters, construcción con {@code @SuperBuilder}).</p>
 */
@Getter
@SuperBuilder
public class Cliente extends Persona {

    /** Identificador de negocio / usuario de acceso. Clave única. */
    private final String clienteId;

    /** Clave de acceso. Dato sensible: nunca se expone en respuestas. */
    private final String contrasena;

    /** Estado del cliente (activo/inactivo). */
    private final Boolean estado;
}
