package com.devsu.quimbaya.cuentas.infrastructure.web;

import com.devsu.quimbaya.cuentas.application.port.in.ActualizarCuentaUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.ConsultarCuentaUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.CrearCuentaUseCase;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.ActualizarCuentaRequest;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.CuentaRequest;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.CuentaResponse;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.ErrorResponse;
import com.devsu.quimbaya.cuentas.infrastructure.web.mapper.CuentaWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
 * Adaptador de entrada (REST) del CRU de Cuenta (F1).
 */
@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
@Tag(name = "Cuentas", description = "Operaciones CRU sobre cuentas (F1)")
public class CuentaController {

    private final CrearCuentaUseCase crearCuentaUseCase;
    private final ConsultarCuentaUseCase consultarCuentaUseCase;
    private final ActualizarCuentaUseCase actualizarCuentaUseCase;
    private final CuentaWebMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear cuenta")
    @ApiResponses({
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Ya existe una cuenta con ese número",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public CuentaResponse crear(@Valid @RequestBody CuentaRequest request) {
        Cuenta cuenta = crearCuentaUseCase.crear(mapper.toCrearCommand(request));
        return mapper.toResponse(cuenta);
    }

    @GetMapping
    @Operation(summary = "Listar cuentas")
    public List<CuentaResponse> listar() {
        return consultarCuentaUseCase.listar().stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cuenta por id")
    @ApiResponse(responseCode = "404", description = "Cuenta no encontrada",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public CuentaResponse obtener(@PathVariable Long id) {
        return mapper.toResponse(consultarCuentaUseCase.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cuenta")
    @ApiResponses({
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cuenta no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public CuentaResponse actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarCuentaRequest request) {
        Cuenta cuenta = actualizarCuentaUseCase.actualizar(id, mapper.toActualizarCommand(request));
        return mapper.toResponse(cuenta);
    }
}
