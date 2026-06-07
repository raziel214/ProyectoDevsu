package com.devsu.quimbaya.cuentas.infrastructure.messaging;

/**
 * Evento de dominio de Cliente recibido desde ms-clientes (vía RabbitMQ).
 *
 * <p>DTO de mensajería (infraestructura): es el formato del mensaje en el bus.
 * El listener lo traduce al dominio ({@code ClienteRef}) antes de invocar el
 * caso de uso, para que la aplicación no conozca RabbitMQ.</p>
 *
 * @param eventType      CREATED, UPDATED o DELETED
 * @param clienteId      clave de negocio del cliente
 * @param nombre         nombre del cliente
 * @param identificacion documento de identidad
 * @param estado         estado del cliente
 * @param timestamp      momento del evento (ISO-8601)
 */
public record ClienteEvent(
        String eventType,
        String clienteId,
        String nombre,
        String identificacion,
        Boolean estado,
        String timestamp
) {
}
