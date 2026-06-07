package com.devsu.quimbaya.cuentas.application.service;

import com.devsu.quimbaya.cuentas.application.port.in.GenerarReporteUseCase;
import com.devsu.quimbaya.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.quimbaya.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.quimbaya.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.model.ClienteRef;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.domain.model.LineaEstadoCuenta;
import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Servicio de aplicación: genera el reporte "Estado de cuenta" (F4).
 *
 * <p>Es una consulta entre agregados: toma las cuentas del cliente y sus
 * movimientos en el rango, y resuelve el nombre del cliente desde la réplica
 * local ({@code cliente_ref}) — sin consultar la BD del otro microservicio
 * (database-per-service + CQRS-lite).</p>
 */
@Service
@RequiredArgsConstructor
public class ReporteService implements GenerarReporteUseCase {

    private final CuentaRepositoryPort cuentaRepository;
    private final MovimientoRepositoryPort movimientoRepository;
    private final ClienteRefRepositoryPort clienteRefRepository;

    @Override
    @Transactional(readOnly = true)
    public List<LineaEstadoCuenta> generar(String clienteId, LocalDateTime desde, LocalDateTime hasta) {
        // Nombre del cliente desde la réplica (si no existe aún, se usa el clienteId).
        String nombreCliente = clienteRefRepository.buscarPorClienteId(clienteId)
                .map(ClienteRef::getNombre)
                .orElse(clienteId);

        List<Cuenta> cuentas = cuentaRepository.listarPorClienteId(clienteId);
        List<LineaEstadoCuenta> lineas = new ArrayList<>();

        for (Cuenta cuenta : cuentas) {
            List<Movimiento> movimientos =
                    movimientoRepository.buscarPorCuentaIdYRango(cuenta.getId(), desde, hasta);

            for (Movimiento m : movimientos) {
                lineas.add(new LineaEstadoCuenta(
                        m.getFecha(),
                        nombreCliente,
                        cuenta.getNumeroCuenta(),
                        cuenta.getTipoCuenta(),
                        cuenta.getSaldoInicial(),
                        cuenta.getEstado(),
                        m.getValor(),
                        m.getSaldo()));
            }
        }

        // Estado de cuenta en orden cronológico (las filas vienen agrupadas por
        // cuenta; las reordenamos por fecha para que el extracto tenga sentido).
        lineas.sort(Comparator.comparing(LineaEstadoCuenta::fecha));
        return lineas;
    }
}
