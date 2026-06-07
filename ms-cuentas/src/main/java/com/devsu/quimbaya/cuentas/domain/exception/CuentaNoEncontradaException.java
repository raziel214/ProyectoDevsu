package com.devsu.quimbaya.cuentas.domain.exception;

/**
 * Se lanza cuando se busca una cuenta que no existe.
 *
 * <p>Excepción de dominio. El adaptador web la traduce a un HTTP 404 Not Found.</p>
 */
public class CuentaNoEncontradaException extends RuntimeException {

    public CuentaNoEncontradaException(Long id) {
        super("Cuenta no encontrada con id: " + id);
    }

    public CuentaNoEncontradaException(String numeroCuenta) {
        super("Cuenta no encontrada con número: " + numeroCuenta);
    }
}
