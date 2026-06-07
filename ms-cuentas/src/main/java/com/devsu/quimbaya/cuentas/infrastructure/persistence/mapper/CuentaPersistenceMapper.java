package com.devsu.quimbaya.cuentas.infrastructure.persistence.mapper;

import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.infrastructure.persistence.entity.CuentaJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Traduce entre el agregado de dominio {@link Cuenta} (POJO inmutable) y la
 * entidad de persistencia {@link CuentaJpaEntity} (JPA). Mapper manual.
 */
@Component
public class CuentaPersistenceMapper {

    public CuentaJpaEntity toEntity(Cuenta cuenta) {
        return CuentaJpaEntity.builder()
                .id(cuenta.getId())
                .numeroCuenta(cuenta.getNumeroCuenta())
                .tipoCuenta(cuenta.getTipoCuenta())
                .saldoInicial(cuenta.getSaldoInicial())
                .saldoDisponible(cuenta.getSaldoDisponible())
                .estado(cuenta.getEstado())
                .clienteId(cuenta.getClienteId())
                .build();
    }

    public Cuenta toDomain(CuentaJpaEntity entity) {
        return Cuenta.builder()
                .id(entity.getId())
                .numeroCuenta(entity.getNumeroCuenta())
                .tipoCuenta(entity.getTipoCuenta())
                .saldoInicial(entity.getSaldoInicial())
                .saldoDisponible(entity.getSaldoDisponible())
                .estado(entity.getEstado())
                .clienteId(entity.getClienteId())
                .build();
    }
}
