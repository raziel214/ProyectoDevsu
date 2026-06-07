package com.devsu.quimbaya.clientes.integration;

import com.devsu.quimbaya.clientes.application.port.in.ConsultarClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.in.CrearClienteCommand;
import com.devsu.quimbaya.clientes.application.port.in.CrearClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.out.ClienteEventPublisherPort;
import com.devsu.quimbaya.clientes.domain.exception.ClienteDuplicadoException;
import com.devsu.quimbaya.clientes.domain.model.Cliente;
import com.devsu.quimbaya.clientes.domain.model.Genero;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prueba de INTEGRACIÓN (F6).
 *
 * <p>Levanta un PostgreSQL real con Testcontainers y valida el CRUD de Cliente
 * con persistencia real y el hasheo BCrypt, atravesando servicio + adaptador
 * JPA + base de datos.</p>
 *
 * <p>El publicador de eventos se mockea ({@code @MockitoBean}) para no depender
 * de RabbitMQ; Vault se desactiva. Solo se necesita Docker (para Postgres).</p>
 */
@SpringBootTest(properties = {
        "spring.cloud.vault.enabled=false",
        "spring.rabbitmq.listener.simple.auto-startup=false",
        "spring.rabbitmq.dynamic=false"
})
@Testcontainers
class ClienteCrudIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");

    @MockitoBean
    private ClienteEventPublisherPort eventPublisher;

    @Autowired
    private CrearClienteUseCase crearClienteUseCase;

    @Autowired
    private ConsultarClienteUseCase consultarClienteUseCase;

    @Test
    @DisplayName("Crea un cliente con contraseña hasheada (BCrypt) y rechaza el clienteId duplicado")
    void crearClientePersisteHasheadoYRechazaDuplicado() {
        CrearClienteCommand cmd = new CrearClienteCommand(
                "Jose Lema", Genero.MASCULINO, 35, "0102030405", "Otavalo", "098254785",
                "jlema", "1234", true);

        Cliente creado = crearClienteUseCase.crear(cmd);

        // Persistido con id
        assertNotNull(creado.getId());
        // La contraseña quedó hasheada con BCrypt (no en texto plano)
        assertNotEquals("1234", creado.getContrasena());
        assertTrue(creado.getContrasena().startsWith("$2"));

        // Se puede leer desde la BD real
        Cliente consultado = consultarClienteUseCase.buscarPorId(creado.getId());
        assertEquals("jlema", consultado.getClienteId());

        // clienteId duplicado → excepción de negocio
        assertThrows(ClienteDuplicadoException.class, () -> crearClienteUseCase.crear(cmd));
    }
}
