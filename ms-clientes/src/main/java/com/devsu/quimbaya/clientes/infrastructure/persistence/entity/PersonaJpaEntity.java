package com.devsu.quimbaya.clientes.infrastructure.persistence.entity;

import com.devsu.quimbaya.clientes.domain.model.Genero;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Base JPA de datos personales. Es un {@code @MappedSuperclass}: NO genera tabla
 * propia; sus columnas se heredan en la tabla de {@link ClienteJpaEntity}.
 *
 * <p>Pertenece a la capa de infraestructura. A diferencia del dominio
 * ({@code domain.model.Persona}), es mutable y conoce JPA. La traducción
 * dominio ↔ entidad la hace un mapper.</p>
 */
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public abstract class PersonaJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Genero genero;

    private Integer edad;

    @Column(nullable = false, unique = true, length = 20)
    private String identificacion;

    @Column(length = 200)
    private String direccion;

    @Column(length = 20)
    private String telefono;
}
