package com.devsu.quimbaya.clientes.domain.exception;

/**
 * Se lanza al intentar crear un cliente con un valor único ya existente
 * (clienteId o identificación).
 *
 * <p>Excepción de dominio. El adaptador web la traduce a un HTTP 409 Conflict.</p>
 */
public class ClienteDuplicadoException extends RuntimeException {

    public ClienteDuplicadoException(String campo, String valor) {
        super("Ya existe un cliente con " + campo + ": " + valor);
    }
}
