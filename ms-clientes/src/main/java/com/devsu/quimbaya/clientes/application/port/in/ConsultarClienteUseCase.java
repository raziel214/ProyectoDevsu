package com.devsu.quimbaya.clientes.application.port.in;

import com.devsu.quimbaya.clientes.domain.model.Cliente;

import java.util.List;

/**
 * Caso de uso: consultar clientes (F1, lado lectura).
 *
 * <p>Agrupa las operaciones de consulta (cohesivas entre sí). Puerto de entrada
 * implementado por el servicio de aplicación.</p>
 */
public interface ConsultarClienteUseCase {

    /** Busca un cliente por su id; lanza excepción si no existe. */
    Cliente buscarPorId(Long id);

    /** Devuelve todos los clientes. */
    List<Cliente> listar();
}
