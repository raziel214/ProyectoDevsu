package com.devsu.quimbaya.clientes.infrastructure.web.dto;

import com.devsu.quimbaya.clientes.domain.model.Genero;

/**
 * DTO de salida del API para un cliente.
 *
 * <p>Record inmutable. <b>No incluye la contraseña</b> (dato sensible: nunca se
 * expone en las respuestas).</p>
 */
public record ClienteResponse(
        Long id,
        String nombre,
        Genero genero,
        Integer edad,
        String identificacion,
        String direccion,
        String telefono,
        String clienteId,
        Boolean estado
) {
}
