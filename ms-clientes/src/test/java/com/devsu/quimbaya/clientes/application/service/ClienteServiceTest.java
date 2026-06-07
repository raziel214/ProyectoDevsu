package com.devsu.quimbaya.clientes.application.service;

import com.devsu.quimbaya.clientes.application.port.in.CrearClienteCommand;
import com.devsu.quimbaya.clientes.application.port.out.ClienteEventPublisherPort;
import com.devsu.quimbaya.clientes.application.port.out.ClienteRepositoryPort;
import com.devsu.quimbaya.clientes.application.port.out.PasswordHasherPort;
import com.devsu.quimbaya.clientes.domain.exception.ClienteDuplicadoException;
import com.devsu.quimbaya.clientes.domain.exception.ClienteNoEncontradoException;
import com.devsu.quimbaya.clientes.domain.model.Cliente;
import com.devsu.quimbaya.clientes.domain.model.Genero;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias del {@link ClienteService} (lógica de negocio del CRUD).
 *
 * <p>Usa Mockito para simular los puertos de salida ({@code ClienteRepositoryPort},
 * {@code PasswordHasherPort}). No levanta Spring ni base de datos: prueba la
 * orquestación y las reglas en aislamiento.</p>
 */
@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepositoryPort clienteRepository;

    @Mock
    private PasswordHasherPort passwordHasher;

    @Mock
    private ClienteEventPublisherPort eventPublisher;

    @InjectMocks
    private ClienteService clienteService;

    private CrearClienteCommand comandoValido() {
        return new CrearClienteCommand("Jose Lema", Genero.MASCULINO, 35,
                "0102030405", "Otavalo sn y principal", "098254785",
                "jlema", "1234", true);
    }

    @Test
    @DisplayName("crear: hashea la contraseña y persiste el cliente")
    void crearDeberiaHashearLaContrasenaYGuardar() {
        CrearClienteCommand cmd = comandoValido();
        when(clienteRepository.existePorClienteId("jlema")).thenReturn(false);
        when(clienteRepository.existePorIdentificacion("0102030405")).thenReturn(false);
        when(passwordHasher.hash("1234")).thenReturn("$2a$10$hashed");
        when(clienteRepository.guardar(any(Cliente.class))).thenAnswer(inv -> inv.getArgument(0));

        Cliente resultado = clienteService.crear(cmd);

        assertEquals("$2a$10$hashed", resultado.getContrasena(), "la contraseña debe quedar hasheada");
        assertEquals("jlema", resultado.getClienteId());
        assertEquals("Jose Lema", resultado.getNombre());
        verify(passwordHasher).hash("1234");
        verify(clienteRepository).guardar(any(Cliente.class));
        verify(eventPublisher).publicarCreado(any(Cliente.class)); // se publica el evento async
    }

    @Test
    @DisplayName("crear: con clienteId duplicado lanza ClienteDuplicadoException")
    void crearConClienteIdDuplicadoDeberiaFallar() {
        CrearClienteCommand cmd = comandoValido();
        when(clienteRepository.existePorClienteId("jlema")).thenReturn(true);

        assertThrows(ClienteDuplicadoException.class, () -> clienteService.crear(cmd));
        verify(passwordHasher, never()).hash(anyString());
        verify(clienteRepository, never()).guardar(any());
    }

    @Test
    @DisplayName("buscarPorId: inexistente lanza ClienteNoEncontradoException")
    void buscarPorIdInexistenteDeberiaFallar() {
        when(clienteRepository.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(ClienteNoEncontradoException.class, () -> clienteService.buscarPorId(99L));
    }

    @Test
    @DisplayName("buscarPorId: existente retorna el cliente")
    void buscarPorIdExistenteDeberiaRetornarCliente() {
        Cliente cliente = Cliente.builder().id(1L).nombre("Jose").clienteId("jlema").build();
        when(clienteRepository.buscarPorId(1L)).thenReturn(Optional.of(cliente));

        Cliente resultado = clienteService.buscarPorId(1L);

        assertEquals("jlema", resultado.getClienteId());
    }

    @Test
    @DisplayName("eliminar: inexistente lanza ClienteNoEncontradoException")
    void eliminarInexistenteDeberiaFallar() {
        when(clienteRepository.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(ClienteNoEncontradoException.class, () -> clienteService.eliminar(99L));
        verify(clienteRepository, never()).eliminarPorId(anyLong());
    }
}
