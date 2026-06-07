package com.devsu.quimbaya.cuentas.infrastructure.web.mapper;

import com.devsu.quimbaya.cuentas.application.port.in.ActualizarCuentaCommand;
import com.devsu.quimbaya.cuentas.application.port.in.CrearCuentaCommand;
import com.devsu.quimbaya.cuentas.domain.model.Cuenta;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.ActualizarCuentaRequest;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.CuentaRequest;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.CuentaResponse;
import org.springframework.stereotype.Component;

/**
 * Traduce entre los DTOs del API y los commands/dominio de Cuenta.
 */
@Component
public class CuentaWebMapper {

    public CrearCuentaCommand toCrearCommand(CuentaRequest r) {
        return new CrearCuentaCommand(
                r.numeroCuenta(), r.tipoCuenta(), r.saldoInicial(), r.estado(), r.clienteId());
    }

    /** En actualización solo se cambian tipoCuenta y estado (campos editables). */
    public ActualizarCuentaCommand toActualizarCommand(ActualizarCuentaRequest r) {
        return new ActualizarCuentaCommand(r.tipoCuenta(), r.estado());
    }

    public CuentaResponse toResponse(Cuenta c) {
        return new CuentaResponse(
                c.getId(), c.getNumeroCuenta(), c.getTipoCuenta(),
                c.getSaldoInicial(), c.getSaldoDisponible(), c.getEstado(), c.getClienteId());
    }
}
