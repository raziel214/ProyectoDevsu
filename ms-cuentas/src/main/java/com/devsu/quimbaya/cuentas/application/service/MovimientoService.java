package com.devsu.quimbaya.cuentas.application.service;

import com.devsu.quimbaya.cuentas.application.port.in.ActualizarMovimientoCommand;
import com.devsu.quimbaya.cuentas.application.port.in.ActualizarMovimientoUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.ConsultarMovimientoUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.RegistrarMovimientoCommand;
import com.devsu.quimbaya.cuentas.application.port.in.RegistrarMovimientoUseCase;
import com.devsu.quimbaya.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.quimbaya.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.quimbaya.cuentas.domain.exception.MovimientoNoEncontradoException;
import com.devsu.quimbaya.cuentas.domain.exception.SaldoNoDisponibleException;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import com.devsu.quimbaya.cuentas.domain.model.TipoMovimiento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Servicio de aplicación: registro y consulta de movimientos (F1, F2, F3).
 *
 * <p>Contiene la regla de negocio estrella: al registrar un movimiento se
 * actualiza el saldo disponible de la cuenta (F2) y, si un retiro lo dejaría
 * negativo, se rechaza con {@link SaldoNoDisponibleException} (F3). La regla
 * vive aquí, en el núcleo, no en el controller.</p>
 */
@Service
@RequiredArgsConstructor
public class MovimientoService implements
        RegistrarMovimientoUseCase,
        ConsultarMovimientoUseCase,
        ActualizarMovimientoUseCase {

    private final MovimientoRepositoryPort movimientoRepository;
    private final CuentaRepositoryPort cuentaRepository;

    @Override
    @Transactional
    public Movimiento registrar(RegistrarMovimientoCommand command) {
        Cuenta cuenta = cuentaRepository.buscarPorNumeroCuenta(command.numeroCuenta())
                .orElseThrow(() -> new CuentaNoEncontradaException(command.numeroCuenta()));

        BigDecimal nuevoSaldo = cuenta.getSaldoDisponible().add(command.valor());

        // F3: no se permite que un retiro deje el saldo en negativo
        if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoNoDisponibleException();
        }

        // F2: actualizar el saldo disponible de la cuenta
        cuentaRepository.guardar(cuenta.toBuilder().saldoDisponible(nuevoSaldo).build());

        // Registrar la transacción
        Movimiento movimiento = Movimiento.builder()
                .fecha(LocalDateTime.now())
                .tipoMovimiento(TipoMovimiento.desde(command.valor()))
                .valor(command.valor())
                .saldo(nuevoSaldo)
                .cuentaId(cuenta.getId())
                .build();

        return movimientoRepository.guardar(movimiento);
    }

    @Override
    @Transactional(readOnly = true)
    public Movimiento buscarPorId(Long id) {
        return movimientoRepository.buscarPorId(id)
                .orElseThrow(() -> new MovimientoNoEncontradoException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Movimiento> listar() {
        return movimientoRepository.listar();
    }

    @Override
    @Transactional
    public Movimiento actualizar(Long id, ActualizarMovimientoCommand command) {
        Movimiento existente = movimientoRepository.buscarPorId(id)
                .orElseThrow(() -> new MovimientoNoEncontradoException(id));

        Cuenta cuenta = cuentaRepository.buscarPorId(existente.getCuentaId())
                .orElseThrow(() -> new CuentaNoEncontradaException(existente.getCuentaId()));

        // Ajustar el saldo de la cuenta por la diferencia (nuevo valor - anterior)
        BigDecimal delta = command.valor().subtract(existente.getValor());
        BigDecimal nuevoSaldoCuenta = cuenta.getSaldoDisponible().add(delta);
        if (nuevoSaldoCuenta.compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoNoDisponibleException();
        }

        cuentaRepository.guardar(cuenta.toBuilder().saldoDisponible(nuevoSaldoCuenta).build());

        Movimiento actualizado = existente.toBuilder()
                .valor(command.valor())
                .tipoMovimiento(TipoMovimiento.desde(command.valor()))
                .saldo(nuevoSaldoCuenta)
                .build();

        return movimientoRepository.guardar(actualizado);
    }
}
