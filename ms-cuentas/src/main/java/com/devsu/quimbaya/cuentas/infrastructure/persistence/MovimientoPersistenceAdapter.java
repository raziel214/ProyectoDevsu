package com.devsu.quimbaya.cuentas.infrastructure.persistence;

import com.devsu.quimbaya.cuentas.application.port.out.MovimientoRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import com.devsu.quimbaya.cuentas.infrastructure.persistence.mapper.MovimientoPersistenceMapper;
import com.devsu.quimbaya.cuentas.infrastructure.persistence.repository.MovimientoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de salida que implementa {@link MovimientoRepositoryPort} con JPA.
 */
@Component
@RequiredArgsConstructor
public class MovimientoPersistenceAdapter implements MovimientoRepositoryPort {

    private final MovimientoJpaRepository jpaRepository;
    private final MovimientoPersistenceMapper mapper;

    @Override
    public Movimiento guardar(Movimiento movimiento) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(movimiento)));
    }

    @Override
    public Optional<Movimiento> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Movimiento> listar() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Movimiento> listarPorCuentaId(Long cuentaId) {
        return jpaRepository.findByCuentaId(cuentaId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Movimiento> buscarPorCuentaIdYRango(Long cuentaId, LocalDateTime desde, LocalDateTime hasta) {
        return jpaRepository.findByCuentaIdAndFechaBetween(cuentaId, desde, hasta)
                .stream().map(mapper::toDomain).toList();
    }
}
