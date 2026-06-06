package com.devsu.quimbaya.clientes.infrastructure.web.dto;

import com.devsu.quimbaya.clientes.domain.model.Genero;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada del API para crear/actualizar un cliente.
 *
 * <p>Record inmutable con validaciones (Bean Validation). El controller lo
 * traduce a un command de aplicación; así el caso de uso no conoce la web.</p>
 */
public record ClienteRequest(

        @NotBlank(message = "el nombre es obligatorio")
        @Size(max = 120)
        String nombre,

        Genero genero,

        @Min(value = 0, message = "la edad no puede ser negativa")
        @Max(value = 120)
        Integer edad,

        @NotBlank(message = "la identificación es obligatoria")
        @Size(max = 20)
        String identificacion,

        @Size(max = 200)
        String direccion,

        @Size(max = 20)
        String telefono,

        @NotBlank(message = "el clienteId es obligatorio")
        @Size(max = 50)
        String clienteId,

        @NotBlank(message = "la contraseña es obligatoria")
        @Size(min = 4, max = 100)
        String contrasena,

        @NotNull(message = "el estado es obligatorio")
        Boolean estado
) {
}
