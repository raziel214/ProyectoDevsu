package com.devsu.quimbaya.cuentas.infrastructure.web;

import com.devsu.quimbaya.cuentas.application.port.in.ActualizarMovimientoUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.ConsultarMovimientoUseCase;
import com.devsu.quimbaya.cuentas.application.port.in.RegistrarMovimientoUseCase;
import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.MovimientoRequest;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.MovimientoResponse;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.MovimientoUpdateRequest;
import com.devsu.quimbaya.cuentas.infrastructure.web.mapper.MovimientoWebMapper;
import io.swagger.v3.oas.annotations.Operation;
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
 * Adaptador de entrada (REST) de Movimientos (F1, F2, F3).
 */
@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
@Tag(name = "Movimientos", description = "Registro y consulta de movimientos (F1, F2, F3)")
public class MovimientoController {

    private final RegistrarMovimientoUseCase registrarMovimientoUseCase;
    private final ConsultarMovimientoUseCase consultarMovimientoUseCase;
    private final ActualizarMovimientoUseCase actualizarMovimientoUseCase;
    private final MovimientoWebMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar movimiento (depósito/retiro)")
    public MovimientoResponse registrar(@Valid @RequestBody MovimientoRequest request) {
        Movimiento movimiento = registrarMovimientoUseCase.registrar(mapper.toRegistrarCommand(request));
        return mapper.toResponse(movimiento);
    }

    @GetMapping
    @Operation(summary = "Listar movimientos")
    public List<MovimientoResponse> listar() {
        return consultarMovimientoUseCase.listar().stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener movimiento por id")
    public MovimientoResponse obtener(@PathVariable Long id) {
        return mapper.toResponse(consultarMovimientoUseCase.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar movimiento")
    public MovimientoResponse actualizar(@PathVariable Long id, @Valid @RequestBody MovimientoUpdateRequest request) {
        Movimiento movimiento = actualizarMovimientoUseCase.actualizar(id, mapper.toActualizarCommand(request));
        return mapper.toResponse(movimiento);
    }
}
