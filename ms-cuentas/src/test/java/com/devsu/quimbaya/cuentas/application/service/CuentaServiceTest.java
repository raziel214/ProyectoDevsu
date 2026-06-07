package com.devsu.quimbaya.cuentas.application.service;

import com.devsu.quimbaya.cuentas.application.port.in.CrearCuentaCommand;
import com.devsu.quimbaya.cuentas.application.port.out.CuentaRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.exception.CuentaDuplicadaException;
import com.devsu.quimbaya.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;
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
 * Pruebas unitarias del {@link CuentaService} (CRU de Cuenta) con Mockito.
 */
@ExtendWith(MockitoExtension.class)
class CuentaServiceTest {

    @Mock
    private CuentaRepositoryPort cuentaRepository;

    @InjectMocks
    private CuentaService cuentaService;

    private CrearCuentaCommand comandoValido() {
        return new CrearCuentaCommand("478758", TipoCuenta.AHORROS, new BigDecimal("2000.00"), true, "jlema");
    }

    @Test
    @DisplayName("crear: el saldo disponible arranca igual al saldo inicial")
    void crearDeberiaIniciarSaldoDisponibleIgualAlInicial() {
        when(cuentaRepository.existePorNumeroCuenta("478758")).thenReturn(false);
        when(cuentaRepository.guardar(any(Cuenta.class))).thenAnswer(inv -> inv.getArgument(0));

        Cuenta cuenta = cuentaService.crear(comandoValido());

        assertEquals(0, cuenta.getSaldoInicial().compareTo(new BigDecimal("2000.00")));
        assertEquals(0, cuenta.getSaldoDisponible().compareTo(new BigDecimal("2000.00")));
        verify(cuentaRepository).guardar(any(Cuenta.class));
    }

    @Test
    @DisplayName("crear: con número duplicado lanza CuentaDuplicadaException")
    void crearConNumeroDuplicadoFalla() {
        when(cuentaRepository.existePorNumeroCuenta("478758")).thenReturn(true);

        assertThrows(CuentaDuplicadaException.class, () -> cuentaService.crear(comandoValido()));
        verify(cuentaRepository, never()).guardar(any());
    }

    @Test
    @DisplayName("buscarPorId inexistente: lanza CuentaNoEncontradaException")
    void buscarPorIdInexistenteFalla() {
        when(cuentaRepository.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.buscarPorId(99L));
    }
}
