package com.devsu.quimbaya.clientes.infrastructure.web;

import com.devsu.quimbaya.clientes.application.port.in.ActualizarClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.in.ConsultarClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.in.CrearClienteUseCase;
import com.devsu.quimbaya.clientes.application.port.in.EliminarClienteUseCase;
import com.devsu.quimbaya.clientes.domain.model.Cliente;
import com.devsu.quimbaya.clientes.infrastructure.web.dto.ClienteRequest;
import com.devsu.quimbaya.clientes.infrastructure.web.dto.ClienteResponse;
import com.devsu.quimbaya.clientes.infrastructure.web.dto.ErrorResponse;
import com.devsu.quimbaya.clientes.infrastructure.web.mapper.ClienteWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Adaptador de entrada (REST) del CRUD de Cliente (F1).
 *
 * <p>Depende de las interfaces de caso de uso (puertos in), no de la
 * implementación. Traduce DTO ↔ command con el mapper web.</p>
 */
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "Operaciones CRUD sobre clientes (F1)")
public class ClienteController {

    private final CrearClienteUseCase crearClienteUseCase;
    private final ConsultarClienteUseCase consultarClienteUseCase;
    private final ActualizarClienteUseCase actualizarClienteUseCase;
    private final EliminarClienteUseCase eliminarClienteUseCase;
    private final ClienteWebMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Ya existe un cliente con ese clienteId o identificación",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ClienteResponse crear(@Valid @RequestBody ClienteRequest request) {
        Cliente cliente = crearClienteUseCase.crear(mapper.toCrearCommand(request));
        return mapper.toResponse(cliente);
    }

    @GetMapping
    @Operation(summary = "Listar clientes")
    public List<ClienteResponse> listar() {
        return consultarClienteUseCase.listar().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por id")
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public ClienteResponse obtener(@PathVariable Long id) {
        return mapper.toResponse(consultarClienteUseCase.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ClienteResponse actualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequest request) {
        Cliente cliente = actualizarClienteUseCase.actualizar(id, mapper.toActualizarCommand(request));
        return mapper.toResponse(cliente);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar cliente")
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public void eliminar(@PathVariable Long id) {
        eliminarClienteUseCase.eliminar(id);
    }
}
