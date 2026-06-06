package com.devsu.quimbaya.clientes.domain.model;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

/**
 * Entidad base del dominio que representa los datos personales comunes.
 *
 * <p>Es la superclase de {@link Cliente} (relación de herencia exigida por el
 * dominio del negocio: "un cliente es un tipo de persona"). Se declara
 * {@code abstract} porque una Persona nunca existe por sí sola en este
 * contexto: siempre es un Cliente (no hay endpoint ni caso de uso de Persona).</p>
 *
 * <p><b>Pureza hexagonal:</b> es un POJO de dominio sin dependencias de
 * frameworks (sin JPA, sin Spring). La representación persistente vive aparte,
 * en la capa de infraestructura ({@code infrastructure.persistence}), y se
 * traduce mediante un mapper. Así el dominio no conoce la base de datos.</p>
 *
 * <p><b>Inmutabilidad:</b> los campos son {@code final} y no se exponen
 * setters. El estado se construye con el patrón Builder ({@code @SuperBuilder},
 * que soporta herencia) y los cambios se modelan reconstruyendo la entidad.</p>
 */
@Getter
@SuperBuilder
public abstract class Persona {

    /** Identificador interno (clave primaria). */
    private final Long id;

    /** Nombre completo de la persona. */
    private final String nombre;

    /** Género (value object de dominio). */
    private final Genero genero;

    /** Edad en años. */
    private final Integer edad;

    /** Documento de identidad. Único a nivel de negocio. */
    private final String identificacion;

    /** Dirección de domicilio. */
    private final String direccion;

    /** Número de teléfono de contacto. */
    private final String telefono;
}
