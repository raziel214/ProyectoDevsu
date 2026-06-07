package com.devsu.quimbaya.cuentas.infrastructure.web.mapper;

import com.devsu.quimbaya.cuentas.domain.model.LineaEstadoCuenta;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.ReporteEstadoCuentaResponse;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;

/**
 * Traduce las líneas de dominio del reporte a la fila de respuesta JSON,
 * formateando la fecha al estilo del ejemplo del enunciado (d/M/yyyy) pero
 * incluyendo la hora: en un estado de cuenta puede haber varios movimientos el
 * mismo día, así que el timestamp completo permite distinguirlos y ordenarlos.
 */
@Component
public class ReporteWebMapper {

    private static final DateTimeFormatter FECHA_FORMATTER = DateTimeFormatter.ofPattern("d/M/yyyy HH:mm:ss");

    public ReporteEstadoCuentaResponse toResponse(LineaEstadoCuenta linea) {
        return new ReporteEstadoCuentaResponse(
                linea.fecha().format(FECHA_FORMATTER),
                linea.cliente(),
                linea.numeroCuenta(),
                linea.tipo(),
                linea.saldoInicial(),
                linea.estado(),
                linea.movimiento(),
                linea.saldoDisponible());
    }
}
