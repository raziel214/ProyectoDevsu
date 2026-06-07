package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.Movimiento;

import java.util.List;

/**
 * Caso de uso: consultar movimientos (F1, lado lectura).
 */
public interface ConsultarMovimientoUseCase {

    /** Busca un movimiento por su id; lanza excepción si no existe. */
    Movimiento buscarPorId(Long id);

    /** Devuelve todos los movimientos. */
    List<Movimiento> listar();
}
