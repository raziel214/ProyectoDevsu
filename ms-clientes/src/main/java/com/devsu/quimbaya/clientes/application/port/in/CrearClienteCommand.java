package com.devsu.quimbaya.clientes.application.port.in;

import com.devsu.quimbaya.clientes.domain.model.Genero;

/**
 * Datos de entrada para crear un cliente (caso de uso {@link CrearClienteUseCase}).
 *
 * <p>Es un {@code record} (inmutable, conciso) que desacopla el caso de uso del
 * mundo externo: el controller traduce el DTO web a este command, de modo que
 * la aplicación no conoce la representación HTTP/JSON.</p>
 *
 * <p>No incluye {@code id} porque al crear aún no existe (lo asigna la BD).
 * La {@code contrasena} llega en texto plano y se hashea antes de persistir.</p>
 */
public record CrearClienteCommand(
        String nombre,
        Genero genero,
        Integer edad,
        String identificacion,
        String direccion,
        String telefono,
        String clienteId,
        String contrasena,
        Boolean estado
) {
}
