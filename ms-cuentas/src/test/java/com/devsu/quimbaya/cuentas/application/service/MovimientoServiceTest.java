package com.devsu.quimbaya.cuentas.application.service;

import com.devsu.quimbaya.cuentas.application.port.in.RegistrarMovimientoCommand;
import com.devsu.quimbaya.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.quimbaya.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.quimbaya.cuentas.domain.exception.MovimientoNoEncontradoException;
import com.devsu.quimbaya.cuentas.domain.exception.SaldoNoDisponibleException;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;
import com.devsu.quimbaya.cuentas.domain.model.TipoMovimiento;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias del {@link MovimientoService} (F2/F3) con Mockito.
 * Simula los repositorios: no levanta Spring ni base de datos.
 */
@ExtendWith(MockitoExtension.class)
class MovimientoServiceTest {

    @Mock
    private MovimientoRepositoryPort movimientoRepository;

    @Mock
    private CuentaRepositoryPort cuentaRepository;

    @InjectMocks
    private MovimientoService movimientoService;

    private Cuenta cuentaConSaldoDisponible(BigDecimal saldo) {
        return Cuenta.builder()
                .id(1L)
                .numeroCuenta("478758")
                .tipoCuenta(TipoCuenta.AHORROS)
                .saldoInicial(new BigDecimal("1000.00"))
                .saldoDisponible(saldo)
                .estado(true)
                .clienteId("jlema")
                .build();
    }

    @Test
    @DisplayName("registrar depósito: actualiza el saldo y guarda el movimiento (F2)")
    void registrarDepositoActualizaSaldoYGuarda() {
        when(cuentaRepository.buscarPorNumeroCuenta("478758"))
                .thenReturn(Optional.of(cuentaConSaldoDisponible(new BigDecimal("100.00"))));
        when(movimientoRepository.guardar(any(Movimiento.class))).thenAnswer(inv -> inv.getArgument(0));

        Movimiento mov = movimientoService.registrar(
                new RegistrarMovimientoCommand("478758", new BigDecimal("500.00"), null));

        assertEquals(0, mov.getSaldo().compareTo(new BigDecimal("600.00")), "saldo = 100 + 500");
        assertEquals(TipoMovimiento.DEPOSITO, mov.getTipoMovimiento());
        verify(cuentaRepository).guardar(any(Cuenta.class)); // se actualizó el saldo de la cuenta
        verify(movimientoRepository).guardar(any(Movimiento.class));
    }

    @Test
    @DisplayName("registrar retiro sin fondos: lanza SaldoNoDisponibleException (F3)")
    void registrarRetiroSinFondosLanzaExcepcion() {
        when(cuentaRepository.buscarPorNumeroCuenta("478758"))
                .thenReturn(Optional.of(cuentaConSaldoDisponible(new BigDecimal("100.00"))));

        SaldoNoDisponibleException ex = assertThrows(SaldoNoDisponibleException.class, () ->
                movimientoService.registrar(new RegistrarMovimientoCommand("478758", new BigDecimal("-500.00"), null)));

        assertEquals("Saldo no disponible", ex.getMessage());
        verify(movimientoRepository, never()).guardar(any());
    }

    @Test
    @DisplayName("registrar con cuenta inexistente: lanza CuentaNoEncontradaException")
    void registrarConCuentaInexistenteFalla() {
        when(cuentaRepository.buscarPorNumeroCuenta("000")).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () ->
                movimientoService.registrar(new RegistrarMovimientoCommand("000", new BigDecimal("100.00"), null)));
    }

    @Test
    @DisplayName("buscarPorId inexistente: lanza MovimientoNoEncontradoException")
    void buscarPorIdInexistenteFalla() {
        when(movimientoRepository.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(MovimientoNoEncontradoException.class, () -> movimientoService.buscarPorId(99L));
    }
}
