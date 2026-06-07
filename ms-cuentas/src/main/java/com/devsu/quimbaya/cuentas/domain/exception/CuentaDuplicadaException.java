package com.devsu.quimbaya.cuentas.domain.exception;

/**
 * Se lanza al intentar crear una cuenta con un número que ya existe.
 *
 * <p>Excepción de dominio. El adaptador web la traduce a un HTTP 409 Conflict.</p>
 */
public class CuentaDuplicadaException extends RuntimeException {

    public CuentaDuplicadaException(String numeroCuenta) {
        super("Ya existe una cuenta con número: " + numeroCuenta);
    }
}
