package com.devsu.quimbaya.clientes.application.port.in;

import com.devsu.quimbaya.clientes.domain.model.Genero;

/**
 * Datos de entrada para actualizar un cliente (caso de uso
 * {@link ActualizarClienteUseCase}).
 *
 * <p>Incluye los campos modificables. No incluye {@code identificacion} ni
 * {@code clienteId} porque son claves de identidad del cliente (no se cambian
 * por una actualización); el cliente a modificar se ubica por su {@code id}.</p>
 *
 * <p>La {@code contrasena} es opcional: si llega, se re-hashea; si es nula, se
 * conserva la actual.</p>
 */
public record ActualizarClienteCommand(
        String nombre,
        Genero genero,
        Integer edad,
        String direccion,
        String telefono,
        String contrasena,
        Boolean estado
) {
}
