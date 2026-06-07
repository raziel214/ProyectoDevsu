package com.devsu.quimbaya.clientes.infrastructure.messaging;

/**
 * Evento de dominio de Cliente que se publica hacia otros microservicios.
 *
 * <p>DTO de mensajería (el formato del mensaje en el bus). Su estructura debe
 * coincidir con la que espera el consumidor (ms-cuentas).</p>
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
