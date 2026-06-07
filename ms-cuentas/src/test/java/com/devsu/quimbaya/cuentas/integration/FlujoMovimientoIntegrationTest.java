package com.devsu.quimbaya.cuentas.integration;

import com.devsu.quimbaya.cuentas.application.port.in.ConsultarCuentaUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.CrearCuentaCommand;
import com.devsu.quimbaya.cuentas.application.port.in.CrearCuentaUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.RegistrarMovimientoCommand;
import com.devsu.quimbaya.cuentas.application.port.in.RegistrarMovimientoUseCase;
import com.devsu.quimbaya.cuentas.domain.exception.SaldoNoDisponibleException;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prueba de INTEGRACIÓN (F6).
 *
 * <p>Levanta un PostgreSQL <b>real</b> con Testcontainers, corre Flyway y valida
 * el flujo F2/F3 (depósito, retiro y "Saldo no disponible") con persistencia
 * real, atravesando servicio + adaptador JPA + base de datos.</p>
 *
 * <p>Vault y el listener de RabbitMQ se desactivan: el test no depende de
 * infraestructura externa, solo de Docker (para el contenedor de Postgres).</p>
 */
@SpringBootTest(properties = {
        "spring.cloud.vault.enabled=false",
        "spring.rabbitmq.listener.simple.auto-startup=false",
        "spring.rabbitmq.dynamic=false"
})
@Testcontainers
class FlujoMovimientoIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");

    @Autowired
    private CrearCuentaUseCase crearCuentaUseCase;

    @Autowired
    private RegistrarMovimientoUseCase registrarMovimientoUseCase;

    @Autowired
    private ConsultarCuentaUseCase consultarCuentaUseCase;

    @Test
    @DisplayName("F2/F3: el depósito actualiza el saldo y el retiro sin fondos lanza 'Saldo no disponible'")
    void flujoDepositoRetiroYSaldoNoDisponible() {
        // 1. Crear una cuenta con saldo inicial 100 (se persiste en el Postgres real)
        Cuenta cuenta = crearCuentaUseCase.crear(new CrearCuentaCommand(
                "9999999999", TipoCuenta.AHORROS, new BigDecimal("100.00"), true, "test"));
        assertEquals(0, cuenta.getSaldoDisponible().compareTo(new BigDecimal("100.00")));

        // 2. F2: depósito de 500 → el saldo pasa a 600
        Movimiento deposito = registrarMovimientoUseCase.registrar(
                new RegistrarMovimientoCommand("9999999999", new BigDecimal("500.00"), "depósito de prueba"));
        assertEquals(0, deposito.getSaldo().compareTo(new BigDecimal("600.00")));

        // El nuevo saldo quedó persistido en la cuenta
        Cuenta cuentaTrasDeposito = consultarCuentaUseCase.buscarPorId(cuenta.getId());
        assertEquals(0, cuentaTrasDeposito.getSaldoDisponible().compareTo(new BigDecimal("600.00")));

        // 3. F3: retiro de 1000 (sin fondos) → SaldoNoDisponibleException
        SaldoNoDisponibleException ex = assertThrows(SaldoNoDisponibleException.class, () ->
                registrarMovimientoUseCase.registrar(
                        new RegistrarMovimientoCommand("9999999999", new BigDecimal("-1000.00"), null)));
        assertTrue(ex.getMessage().contains("Saldo no disponible"));

        // 4. El saldo NO cambió tras el retiro rechazado (sigue en 600)
        Cuenta cuentaFinal = consultarCuentaUseCase.buscarPorId(cuenta.getId());
        assertEquals(0, cuentaFinal.getSaldoDisponible().compareTo(new BigDecimal("600.00")));
    }
}
