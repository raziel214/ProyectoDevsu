package com.devsu.quimbaya.cuentas.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA de la réplica de cliente (tabla {@code cliente_ref}).
 *
 * <p>La clave primaria es {@code cliente_id} (la clave de negocio del cliente),
 * no un id autogenerado: así el {@code save} actúa como upsert idempotente al
 * consumir eventos.</p>
 */
@Entity
@Table(name = "cliente_ref")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteRefJpaEntity {

    @Id
    @Column(name = "cliente_id", length = 50)
    private String clienteId;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(length = 20)
    private String identificacion;

    @Column(nullable = false)
    private Boolean estado;
}
