package com.devsu.quimbaya.cuentas.infrastructure.persistence.repository;

import com.devsu.quimbaya.cuentas.infrastructure.persistence.entity.ClienteRefJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio Spring Data JPA para {@link ClienteRefJpaEntity}.
 * La clave es {@code String} (el clienteId).
 */
public interface ClienteRefJpaRepository extends JpaRepository<ClienteRefJpaEntity, String> {
}
