package com.devsu.quimbaya.cuentas.infrastructure.persistence.repository;

import com.devsu.quimbaya.cuentas.infrastructure.persistence.entity.CuentaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para {@link CuentaJpaEntity}.
 */
public interface CuentaJpaRepository extends JpaRepository<CuentaJpaEntity, Long> {

    Optional<CuentaJpaEntity> findByNumeroCuenta(String numeroCuenta);

    List<CuentaJpaEntity> findByClienteId(String clienteId);

    boolean existsByNumeroCuenta(String numeroCuenta);
}
