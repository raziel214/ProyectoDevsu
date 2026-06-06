package com.devsu.quimbaya.clientes.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Entidad JPA del cliente. Mapea a la tabla {@code cliente}, que incluye tanto
 * las columnas heredadas de {@link PersonaJpaEntity} como las propias.
 *
 * <p>Modelo de persistencia (infraestructura), separado del agregado de dominio
 * {@code domain.model.Cliente}. La conversión entre ambos la realiza el
 * {@code ClientePersistenceMapper}.</p>
 */
@Entity
@Table(name = "cliente")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class ClienteJpaEntity extends PersonaJpaEntity {

    @Column(name = "cliente_id", nullable = false, unique = true, length = 50)
    private String clienteId;

    /** Contraseña hasheada con BCrypt (nunca en texto plano). */
    @Column(nullable = false)
    private String contrasena;

    @Column(nullable = false)
    private Boolean estado;
}
