package com.devsu.quimbaya.cuentas.domain.exception;

/**
 * Se lanza al intentar un retiro que dejaría la cuenta en saldo negativo (F3).
 *
 * <p>El mensaje es exactamente "Saldo no disponible", como pide el enunciado.
 * El adaptador web la traduce a un HTTP 422 Unprocessable Entity.</p>
 */
public class SaldoNoDisponibleException extends RuntimeException {

    public SaldoNoDisponibleException() {
        super("Saldo no disponible");
    }
}
