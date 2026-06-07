package com.devsu.quimbaya.cuentas.infrastructure.persistence.mapper;

import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import com.devsu.quimbaya.cuentas.infrastructure.persistence.entity.MovimientoJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Traduce entre el dominio {@link Movimiento} (POJO inmutable) y la entidad de
 * persistencia {@link MovimientoJpaEntity} (JPA). Mapper manual.
 */
@Component
public class MovimientoPersistenceMapper {

    public MovimientoJpaEntity toEntity(Movimiento movimiento) {
        return MovimientoJpaEntity.builder()
                .id(movimiento.getId())
                .fecha(movimiento.getFecha())
                .tipoMovimiento(movimiento.getTipoMovimiento())
                .valor(movimiento.getValor())
                .saldo(movimiento.getSaldo())
                .cuentaId(movimiento.getCuentaId())
                .descripcion(movimiento.getDescripcion())
                .build();
    }

    public Movimiento toDomain(MovimientoJpaEntity entity) {
        return Movimiento.builder()
                .id(entity.getId())
                .fecha(entity.getFecha())
                .tipoMovimiento(entity.getTipoMovimiento())
                .valor(entity.getValor())
                .saldo(entity.getSaldo())
                .cuentaId(entity.getCuentaId())
                .descripcion(entity.getDescripcion())
                .build();
    }
}
