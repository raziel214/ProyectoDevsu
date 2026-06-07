package com.devsu.quimbaya.cuentas.infrastructure.web;

import com.devsu.quimbaya.cuentas.application.port.in.GenerarReporteUseCase;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.ReporteEstadoCuentaResponse;
import com.devsu.quimbaya.cuentas.infrastructure.web.mapper.ReporteWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * Adaptador de entrada (REST) del reporte "Estado de cuenta" (F4).
 *
 * <p>{@code GET /api/reportes?fechaInicio=&fechaFin=&cliente=} devuelve un JSON
 * con las cuentas del cliente, sus saldos y el detalle de movimientos en el
 * rango de fechas.</p>
 */
@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
@Tag(name = "Reportes", description = "Reporte de estado de cuenta (F4)")
public class ReporteController {

    private final GenerarReporteUseCase generarReporteUseCase;
    private final ReporteWebMapper mapper;

    @GetMapping
    @Operation(summary = "Estado de cuenta por rango de fechas y cliente")
    public List<ReporteEstadoCuentaResponse> estadoDeCuenta(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @RequestParam String cliente) {

        LocalDateTime desde = fechaInicio.atStartOfDay();
        LocalDateTime hasta = fechaFin.atTime(LocalTime.MAX);

        return generarReporteUseCase.generar(cliente, desde, hasta).stream()
                .map(mapper::toResponse)
                .toList();
    }
}
