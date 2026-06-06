package com.devsu.quimbaya.clientes.application.port.in;

import com.devsu.quimbaya.clientes.domain.model.Cliente;

/**
 * Caso de uso: crear un cliente (F1).
 *
 * <p>Puerto de entrada. Lo implementa el servicio de aplicación y lo invoca el
 * adaptador web (controller). Una interfaz por caso de uso = Segregación de
 * Interfaces (SOLID-I).</p>
 */
public interface CrearClienteUseCase {

    /**
     * Crea un cliente a partir del command.
     *
     * @return el cliente creado (con su id asignado)
     */
    Cliente crear(CrearClienteCommand command);
}
