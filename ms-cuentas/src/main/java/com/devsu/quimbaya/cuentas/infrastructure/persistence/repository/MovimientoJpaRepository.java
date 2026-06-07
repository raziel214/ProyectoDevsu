package com.devsu.quimbaya.cuentas.infrastructure.persistence.repository;

import com.devsu.quimbaya.cuentas.infrastructure.persistence.entity.MovimientoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositorio Spring Data JPA para {@link MovimientoJpaEntity}.
 */
public interface MovimientoJpaRepository extends JpaRepository<MovimientoJpaEntity, Long> {

    List<MovimientoJpaEntity> findByCuentaId(Long cuentaId);

    /** Movimientos de una cuenta entre dos fechas (reporte F4). */
    List<MovimientoJpaEntity> findByCuentaIdAndFechaBetween(Long cuentaId, LocalDateTime desde, LocalDateTime hasta);
}
