package com.devsu.quimbaya.cuentas.application.service;

import com.devsu.quimbaya.cuentas.application.port.in.SincronizarClienteUseCase;
import com.devsu.quimbaya.cuentas.application.port.out.ClienteRefRepositoryPort;
import com.devsu.quimbaya.cuentas.domain.model.ClienteRef;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio de aplicación: mantiene la réplica local de clientes
 * ({@link ClienteRef}) sincronizada con los eventos del microservicio de
 * Clientes.
 */
@Service
@RequiredArgsConstructor
public class SincronizarClienteRefService implements SincronizarClienteUseCase {

    private final ClienteRefRepositoryPort clienteRefRepository;

    @Override
    @Transactional
    public void sincronizar(ClienteRef clienteRef) {
        clienteRefRepository.guardar(clienteRef); // upsert idempotente
    }

    @Override
    @Transactional
    public void eliminar(String clienteId) {
        clienteRefRepository.eliminarPorClienteId(clienteId);
    }
}
