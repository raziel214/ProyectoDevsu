package com.devsu.quimbaya.clientes.infrastructure.persistence.mapper;

import com.devsu.quimbaya.clientes.domain.model.Cliente;
import com.devsu.quimbaya.clientes.infrastructure.persistence.entity.ClienteJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Traduce entre el agregado de dominio {@link Cliente} (POJO puro, inmutable) y
 * la entidad de persistencia {@link ClienteJpaEntity} (JPA, mutable).
 *
 * <p>Esta traducción es lo que permite mantener el dominio libre de JPA en el
 * Hexagonal estricto. Es un mapper manual (explícito y sin dependencias extra).</p>
 */
@Component
public class ClientePersistenceMapper {

    /** Dominio → entidad JPA (para guardar). */
    public ClienteJpaEntity toEntity(Cliente cliente) {
        return ClienteJpaEntity.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .genero(cliente.getGenero())
                .edad(cliente.getEdad())
                .identificacion(cliente.getIdentificacion())
                .direccion(cliente.getDireccion())
                .telefono(cliente.getTelefono())
                .clienteId(cliente.getClienteId())
                .contrasena(cliente.getContrasena())
                .estado(cliente.getEstado())
                .build();
    }

    /** Entidad JPA → dominio (al leer). */
    public Cliente toDomain(ClienteJpaEntity entity) {
        return Cliente.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .genero(entity.getGenero())
                .edad(entity.getEdad())
                .identificacion(entity.getIdentificacion())
                .direccion(entity.getDireccion())
                .telefono(entity.getTelefono())
                .clienteId(entity.getClienteId())
                .contrasena(entity.getContrasena())
                .estado(entity.getEstado())
                .build();
    }
}
