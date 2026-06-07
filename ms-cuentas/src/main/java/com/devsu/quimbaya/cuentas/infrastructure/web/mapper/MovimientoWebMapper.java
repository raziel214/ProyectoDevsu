package com.devsu.quimbaya.cuentas.infrastructure.web.mapper;

import com.devsu.quimbaya.cuentas.application.port.in.ActualizarMovimientoCommand;
import com.devsu.quimbaya.cuentas.application.port.in.RegistrarMovimientoCommand;
import com.devsu.quimbaya.cuentas.domain.model.Movimiento;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.MovimientoRequest;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.MovimientoResponse;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.MovimientoUpdateRequest;
import org.springframework.stereotype.Component;

/**
 * Traduce entre los DTOs del API y los commands/dominio de Movimiento.
 */
@Component
public class MovimientoWebMapper {

    public RegistrarMovimientoCommand toRegistrarCommand(MovimientoRequest r) {
        return new RegistrarMovimientoCommand(r.numeroCuenta(), r.valor(), r.descripcion());
    }

    public ActualizarMovimientoCommand toActualizarCommand(MovimientoUpdateRequest r) {
        return new ActualizarMovimientoCommand(r.descripcion());
    }

    public MovimientoResponse toResponse(Movimiento m) {
        return new MovimientoResponse(
                m.getId(), m.getFecha(), m.getTipoMovimiento(),
                m.getValor(), m.getSaldo(), m.getCuentaId(), m.getDescripcion());
    }
}
