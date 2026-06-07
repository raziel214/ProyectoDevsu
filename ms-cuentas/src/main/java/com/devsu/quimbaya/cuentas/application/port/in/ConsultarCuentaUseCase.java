package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.Cuenta;

import java.util.List;

/**
 * Caso de uso: consultar cuentas (F1, lado lectura).
 *
 * <p>Agrupa las operaciones de consulta (cohesivas entre sí).</p>
 */
public interface ConsultarCuentaUseCase {

    /** Busca una cuenta por su id; lanza excepción si no existe. */
    Cuenta buscarPorId(Long id);

    /** Devuelve todas las cuentas. */
    List<Cuenta> listar();
}
