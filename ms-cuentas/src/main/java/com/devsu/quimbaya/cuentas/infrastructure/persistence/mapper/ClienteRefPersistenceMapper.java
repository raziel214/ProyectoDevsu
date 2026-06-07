package com.devsu.quimbaya.cuentas.infrastructure.persistence.mapper;

import com.devsu.quimbaya.cuentas.domain.model.ClienteRef;
import com.devsu.quimbaya.cuentas.infrastructure.persistence.entity.ClienteRefJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Traduce entre el dominio {@link ClienteRef} y la entidad JPA
 * {@link ClienteRefJpaEntity}. Mapper manual.
 */
@Component
public class ClienteRefPersistenceMapper {

    public ClienteRefJpaEntity toEntity(ClienteRef ref) {
        return ClienteRefJpaEntity.builder()
                .clienteId(ref.getClienteId())
                .nombre(ref.getNombre())
                .identificacion(ref.getIdentificacion())
                .estado(ref.getEstado())
                .build();
    }

    public ClienteRef toDomain(ClienteRefJpaEntity entity) {
        return ClienteRef.builder()
                .clienteId(entity.getClienteId())
                .nombre(entity.getNombre())
                .identificacion(entity.getIdentificacion())
                .estado(entity.getEstado())
                .build();
    }
}
