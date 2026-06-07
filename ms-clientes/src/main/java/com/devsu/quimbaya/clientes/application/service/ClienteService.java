package com.devsu.quimbaya.clientes.application.service;

import com.devsu.quimbaya.clientes.application.port.in.ActualizarClienteCommand;
import com.devsu.quimbaya.clientes.application.port.in.ActualizarClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.in.ConsultarClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.in.CrearClienteCommand;
import com.devsu.quimbaya.clientes.application.port.in.CrearClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.in.EliminarClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.out.ClienteEventPublisherPort;
import com.devsu.quimbaya.clientes.application.port.out.ClienteRepositoryPort;
import com.devsu.quimbaya.clientes.application.port.out.PasswordHasherPort;
import com.devsu.quimbaya.clientes.domain.exception.ClienteDuplicadoException;
import com.devsu.quimbaya.clientes.domain.exception.ClienteNoEncontradoException;
import com.devsu.quimbaya.clientes.domain.model.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio de aplicación: implementa los casos de uso del CRUD de Cliente (F1) y
 * publica eventos de dominio para sincronizar el microservicio de Cuentas
 * (comunicación asíncrona).
 */
@Service
@RequiredArgsConstructor
public class ClienteService implements
        CrearClienteUseCase,
        ConsultarClienteUseCase,
        ActualizarClienteUseCase,
        EliminarClienteUseCase {

    private final ClienteRepositoryPort clienteRepository;
    private final PasswordHasherPort passwordHasher;
    private final ClienteEventPublisherPort eventPublisher;

    @Override
    @Transactional
    public Cliente crear(CrearClienteCommand command) {
        validarUnicidad(command.clienteId(), command.identificacion());

        Cliente cliente = Cliente.builder()
                .nombre(command.nombre())
                .genero(command.genero())
                .edad(command.edad())
                .identificacion(command.identificacion())
                .direccion(command.direccion())
                .telefono(command.telefono())
                .clienteId(command.clienteId())
                .contrasena(passwordHasher.hash(command.contrasena()))
                .estado(command.estado() != null ? command.estado() : Boolean.TRUE)
                .build();

        Cliente guardado = clienteRepository.guardar(cliente);
        eventPublisher.publicarCreado(guardado);
        return guardado;
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente buscarPorId(Long id) {
        return clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> listar() {
        return clienteRepository.listar();
    }

    @Override
    @Transactional
    public Cliente actualizar(Long id, ActualizarClienteCommand command) {
        Cliente existente = clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));

        // La contraseña solo se re-hashea si llega una nueva; si no, se conserva.
        String contrasena = command.contrasena() != null
                ? passwordHasher.hash(command.contrasena())
                : existente.getContrasena();

        // Inmutabilidad: se reconstruye el agregado conservando su identidad.
        Cliente actualizado = Cliente.builder()
                .id(existente.getId())
                .identificacion(existente.getIdentificacion()) // identidad: no cambia
                .clienteId(existente.getClienteId())           // identidad: no cambia
                .nombre(command.nombre())
                .genero(command.genero())
                .edad(command.edad())
                .direccion(command.direccion())
                .telefono(command.telefono())
                .contrasena(contrasena)
                .estado(command.estado())
                .build();

        Cliente guardado = clienteRepository.guardar(actualizado);
        eventPublisher.publicarActualizado(guardado);
        return guardado;
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Cliente existente = clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
        clienteRepository.eliminarPorId(id);
        eventPublisher.publicarEliminado(existente.getClienteId());
    }

    /** Garantiza que clienteId e identificación no estén ya registrados. */
    private void validarUnicidad(String clienteId, String identificacion) {
        if (clienteRepository.existePorClienteId(clienteId)) {
            throw new ClienteDuplicadoException("clienteId", clienteId);
        }
        if (clienteRepository.existePorIdentificacion(identificacion)) {
            throw new ClienteDuplicadoException("identificacion", identificacion);
        }
    }
}
