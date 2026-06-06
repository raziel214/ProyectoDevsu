package com.devsu.quimbaya.clientes.application.port.in;

import com.devsu.quimbaya.clientes.domain.model.Cliente;

/**
 * Caso de uso: actualizar un cliente (F1).
 *
 * <p>Puerto de entrada implementado por el servicio de aplicación.</p>
 */
public interface ActualizarClienteUseCase {

    /**
     * Actualiza el cliente identificado por {@code id} con los datos del command.
     *
     * @return el cliente actualizado
     */
    Cliente actualizar(Long id, ActualizarClienteCommand command);
}
