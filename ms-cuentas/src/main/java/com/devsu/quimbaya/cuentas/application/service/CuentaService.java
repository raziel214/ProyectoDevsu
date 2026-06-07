package com.devsu.quimbaya.cuentas.application.service;

import com.devsu.quimbaya.cuentas.application.port.in.ActualizarCuentaCommand;
import com.devsu.quimbaya.cuentas.application.port.in.ActualizarCuentaUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.ConsultarCuentaUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.CrearCuentaCommand;
import com.devsu.quimbaya.cuentas.application.port.in.CrearCuentaUseCase;
import com.devsu.quimbaya.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.exception.CuentaDuplicadaException;
import com.devsu.quimbaya.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Servicio de aplicación: implementa el CRU de Cuenta (F1).
 *
 * <p>Orquesta las reglas (unicidad del número, saldo inicial = disponible al
 * crear) y delega la persistencia en el puerto de salida (DIP).</p>
 */
@Service
@RequiredArgsConstructor
public class CuentaService implements
        CrearCuentaUseCase,
        ConsultarCuentaUseCase,
        ActualizarCuentaUseCase {

    private final CuentaRepositoryPort cuentaRepository;

    @Override
    @Transactional
    public Cuenta crear(CrearCuentaCommand command) {
        if (cuentaRepository.existePorNumeroCuenta(command.numeroCuenta())) {
            throw new CuentaDuplicadaException(command.numeroCuenta());
        }

        BigDecimal saldoInicial = command.saldoInicial() != null
                ? command.saldoInicial()
                : BigDecimal.ZERO;

        Cuenta cuenta = Cuenta.builder()
                .numeroCuenta(command.numeroCuenta())
                .tipoCuenta(command.tipoCuenta())
                .saldoInicial(saldoInicial)
                .saldoDisponible(saldoInicial) // al crear, el disponible parte del inicial
                .estado(command.estado() != null ? command.estado() : Boolean.TRUE)
                .clienteId(command.clienteId())
                .build();

        return cuentaRepository.guardar(cuenta);
    }

    @Override
    @Transactional(readOnly = true)
    public Cuenta buscarPorId(Long id) {
        return cuentaRepository.buscarPorId(id)
                .orElseThrow(() -> new CuentaNoEncontradaException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cuenta> listar() {
        return cuentaRepository.listar();
    }

    @Override
    @Transactional
    public Cuenta actualizar(Long id, ActualizarCuentaCommand command) {
        Cuenta existente = cuentaRepository.buscarPorId(id)
                .orElseThrow(() -> new CuentaNoEncontradaException(id));

        // Inmutabilidad: se reconstruye conservando identidad y saldos.
        Cuenta actualizada = existente.toBuilder()
                .tipoCuenta(command.tipoCuenta() != null ? command.tipoCuenta() : existente.getTipoCuenta())
                .estado(command.estado() != null ? command.estado() : existente.getEstado())
                .build();

        return cuentaRepository.guardar(actualizada);
    }
}
