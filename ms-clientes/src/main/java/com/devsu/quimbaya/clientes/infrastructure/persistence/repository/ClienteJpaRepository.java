package com.devsu.quimbaya.clientes.infrastructure.persistence.repository;

import com.devsu.quimbaya.clientes.infrastructure.persistence.entity.ClienteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para {@link ClienteJpaEntity}.
 *
 * <p>Detalle de infraestructura: provee el CRUD básico ({@code JpaRepository}) y
 * consultas derivadas por nombre de método. Lo usa el adaptador de persistencia,
 * que es quien implementa el puerto del dominio.</p>
 */
public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity, Long> {

    Optional<ClienteJpaEntity> findByClienteId(String clienteId);

    boolean existsByClienteId(String clienteId);

    boolean existsByIdentificacion(String identificacion);
}
