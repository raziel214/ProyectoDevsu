package com.devsu.quimbaya.cuentas.application.port.in;

import com.devsu.quimbaya.cuentas.domain.model.LineaEstadoCuenta;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Caso de uso: generar el reporte "Estado de cuenta" (F4).
 *
 * <p>Devuelve las líneas (cuenta + movimiento + cliente) de un cliente dentro de
 * un rango de fechas.</p>
 */
public interface GenerarReporteUseCase {

    List<LineaEstadoCuenta> generar(String clienteId, LocalDateTime desde, LocalDateTime hasta);
}
