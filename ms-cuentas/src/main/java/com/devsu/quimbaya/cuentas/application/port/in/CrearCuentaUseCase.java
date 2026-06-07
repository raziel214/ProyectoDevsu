package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.Cuenta;

/**
 * Caso de uso: crear una cuenta (F1).
 *
 * <p>Puerto de entrada. Una interfaz por caso de uso (Segregación de
 * Interfaces). Lo implementa el servicio de aplicación y lo invoca el
 * controller.</p>
 */
public interface CrearCuentaUseCase {

    /** Crea una cuenta a partir del command; devuelve la cuenta creada (con id). */
    Cuenta crear(CrearCuentaCommand command);
}
