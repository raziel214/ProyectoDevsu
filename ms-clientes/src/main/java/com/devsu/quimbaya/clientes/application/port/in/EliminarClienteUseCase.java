package com.devsu.quimbaya.clientes.application.port.in;

/**
 * Caso de uso: eliminar un cliente (F1).
 *
 * <p>Puerto de entrada implementado por el servicio de aplicación.</p>
 */
public interface EliminarClienteUseCase {

    /** Elimina el cliente identificado por {@code id}; falla si no existe. */
    void eliminar(Long id);
}
