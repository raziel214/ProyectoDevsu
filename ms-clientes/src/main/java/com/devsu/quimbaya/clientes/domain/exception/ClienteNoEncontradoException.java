package com.devsu.quimbaya.clientes.domain.exception;

/**
 * Se lanza cuando se busca un cliente que no existe.
 *
 * <p>Excepción de dominio (sin dependencias de frameworks). El adaptador web
 * (GlobalExceptionHandler) la traduce a un HTTP 404 Not Found.</p>
 */
public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(Long id) {
        super("Cliente no encontrado con id: " + id);
    }
}
