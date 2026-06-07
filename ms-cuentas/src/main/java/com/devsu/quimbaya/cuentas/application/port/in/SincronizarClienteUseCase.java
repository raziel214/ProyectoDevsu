package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.ClienteRef;

/**
 * Caso de uso: sincronizar la réplica local de clientes a partir de los eventos
 * recibidos de ms-clientes (comunicación asíncrona).
 *
 * <p>Lo invoca el adaptador de mensajería (listener de RabbitMQ). La aplicación
 * no conoce el transporte; solo recibe el dato de dominio a sincronizar.</p>
 */
public interface SincronizarClienteUseCase {

    /** Alta/actualización de la réplica (eventos CREATED/UPDATED). Idempotente. */
    void sincronizar(ClienteRef clienteRef);

    /** Baja de la réplica (evento DELETED). */
    void eliminar(String clienteId);
}
