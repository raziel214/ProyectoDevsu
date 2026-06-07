package com.devsu.quimbaya.cuentas.domain.exception;

/**
 * Se lanza cuando se busca un movimiento que no existe.
 *
 * <p>Excepción de dominio. El adaptador web la traduce a un HTTP 404 Not Found.</p>
 */
public class MovimientoNoEncontradoException extends RuntimeException {

    public MovimientoNoEncontradoException(Long id) {
        super("Movimiento no encontrado con id: " + id);
    }
}
