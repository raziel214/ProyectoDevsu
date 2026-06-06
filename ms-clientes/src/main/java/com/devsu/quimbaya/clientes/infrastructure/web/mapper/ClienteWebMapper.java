package com.devsu.quimbaya.clientes.infrastructure.web.mapper;

import com.devsu.quimbaya.clientes.application.port.in.ActualizarClienteCommand;
import com.devsu.quimbaya.clientes.application.port.in.CrearClienteCommand;
import com.devsu.quimbaya.clientes.domain.model.Cliente;
import com.devsu.quimbaya.clientes.infrastructure.web.dto.ClienteRequest;
import com.devsu.quimbaya.clientes.infrastructure.web.dto.ClienteResponse;
import org.springframework.stereotype.Component;

/**
 * Traduce entre los DTOs del API y los commands/dominio de la aplicación.
 * Mantiene el caso de uso aislado de la representación HTTP/JSON.
 */
@Component
public class ClienteWebMapper {

    public CrearClienteCommand toCrearCommand(ClienteRequest r) {
        return new CrearClienteCommand(
                r.nombre(), r.genero(), r.edad(), r.identificacion(),
                r.direccion(), r.telefono(), r.clienteId(), r.contrasena(), r.estado());
    }

    /** En actualización no se cambian identificación ni clienteId (identidad). */
    public ActualizarClienteCommand toActualizarCommand(ClienteRequest r) {
        return new ActualizarClienteCommand(
                r.nombre(), r.genero(), r.edad(),
                r.direccion(), r.telefono(), r.contrasena(), r.estado());
    }

    public ClienteResponse toResponse(Cliente c) {
        return new ClienteResponse(
                c.getId(), c.getNombre(), c.getGenero(), c.getEdad(),
                c.getIdentificacion(), c.getDireccion(), c.getTelefono(),
                c.getClienteId(), c.getEstado());
    }
}
