package com.devsu.quimbaya.cuentas.domain.model;

import lombok.Builder;
import lombok.Getter;

/**
 * Réplica local de solo lectura de un Cliente (read-model / CQRS-lite).
 *
 * <p>ms-cuentas NO es dueño de los clientes (eso es ms-clientes). Mantiene esta
 * copia mínima —sincronizada de forma asíncrona vía eventos de RabbitMQ— para
 * resolver el nombre del cliente en el reporte (F4) sin consultar la BD del
 * otro microservicio (database-per-service).</p>
 *
 * <p>La clave es {@code clienteId} (la clave de negocio del cliente).</p>
 */
@Getter
@Builder(toBuilder = true)
public class ClienteRef {

    /** Identificador de negocio del cliente (clave de la réplica). */
    private final String clienteId;

    /** Nombre del cliente (lo que necesita el reporte). */
    private final String nombre;

    /** Documento de identidad. */
    private final String identificacion;

    /** Estado del cliente. */
    private final Boolean estado;
}
