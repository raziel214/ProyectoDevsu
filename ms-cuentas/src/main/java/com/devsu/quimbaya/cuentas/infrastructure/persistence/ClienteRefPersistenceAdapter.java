package com.devsu.quimbaya.cuentas.infrastructure.persistence;

import com.devsu.quimbaya.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.model.ClienteRef;
import com.devsu.quimbaya.cuentas.infrastructure.persistence.mapper.ClienteRefPersistenceMapper;
import com.devsu.quimbaya.cuentas.infrastructure.persistence.repository.ClienteRefJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adaptador de salida que implementa {@link ClienteRefRepositoryPort} con JPA.
 *
 * <p>{@code guardar} es un upsert idempotente (la PK es el clienteId, así que
 * {@code save} inserta o actualiza). {@code eliminar} es no-op si no existe.</p>
 */
@Component
@RequiredArgsConstructor
public class ClienteRefPersistenceAdapter implements ClienteRefRepositoryPort {

    private final ClienteRefJpaRepository jpaRepository;
    private final ClienteRefPersistenceMapper mapper;

    @Override
    public void guardar(ClienteRef clienteRef) {
        jpaRepository.save(mapper.toEntity(clienteRef));
    }

    @Override
    public Optional<ClienteRef> buscarPorClienteId(String clienteId) {
        return jpaRepository.findById(clienteId).map(mapper::toDomain);
    }

    @Override
    public void eliminarPorClienteId(String clienteId) {
        jpaRepository.findById(clienteId).ifPresent(jpaRepository::delete);
    }
}
