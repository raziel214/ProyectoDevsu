package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.Cuenta;

/**
 * Caso de uso: actualizar una cuenta (F1).
 */
public interface ActualizarCuentaUseCase {

    /**
     * Actualiza la cuenta identificada por {@code id} con los datos del command.
     *
     * @return la cuenta actualizada
     */
    Cuenta actualizar(Long id, ActualizarCuentaCommand command);
}
