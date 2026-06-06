package com.devsu.quimbaya.clientes.infrastructure.persistence;

import com.devsu.quimbaya.clientes.application.port.out.ClienteRepositoryPort;
import com.devsu.quimbaya.clientes.domain.model.Cliente;
import com.devsu.quimbaya.clientes.infrastructure.persistence.entity.ClienteJpaEntity;
import com.devsu.quimbaya.clientes.infrastructure.persistence.mapper.ClientePersistenceMapper;
import com.devsu.quimbaya.clientes.infrastructure.persistence.repository.ClienteJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de salida que implementa {@link ClienteRepositoryPort} usando JPA.
 *
 * <p>Es el "puente" entre la aplicación (que solo conoce el puerto) y la
 * infraestructura (Spring Data + entidad JPA). Convierte dominio ↔ entidad con
 * el mapper. Patrón <b>Adapter</b>, base de Ports &amp; Adapters.</p>
 */
@Component
@RequiredArgsConstructor
public class ClientePersistenceAdapter implements ClienteRepositoryPort {

    private final ClienteJpaRepository jpaRepository;
    private final ClientePersistenceMapper mapper;

    @Override
    public Cliente guardar(Cliente cliente) {
        ClienteJpaEntity entity = mapper.toEntity(cliente);
        ClienteJpaEntity guardado = jpaRepository.save(entity);
        return mapper.toDomain(guardado);
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Cliente> buscarPorClienteId(String clienteId) {
        return jpaRepository.findByClienteId(clienteId).map(mapper::toDomain);
    }

    @Override
    public List<Cliente> listar() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void eliminarPorId(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existePorClienteId(String clienteId) {
        return jpaRepository.existsByClienteId(clienteId);
    }

    @Override
    public boolean existePorIdentificacion(String identificacion) {
        return jpaRepository.existsByIdentificacion(identificacion);
    }
}
