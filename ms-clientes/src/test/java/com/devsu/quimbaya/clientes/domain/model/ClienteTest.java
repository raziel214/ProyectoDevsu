package com.devsu.quimbaya.clientes.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prueba unitaria de la entidad de dominio {@link Cliente} (F5).
 *
 * <p>Verifica la construcción del agregado y la relación de herencia con
 * {@link Persona} ("un cliente es un tipo de persona"). Es una prueba pura:
 * sin Spring, sin base de datos.</p>
 */
class ClienteTest {

    @Test
    @DisplayName("Construye un Cliente con sus datos propios y los heredados de Persona")
    void deberiaConstruirClienteConDatosPropiosYHeredados() {
        Cliente cliente = Cliente.builder()
                .id(1L)
                .nombre("Jose Lema")
                .genero(Genero.MASCULINO)
                .edad(35)
                .identificacion("0102030405")
                .direccion("Otavalo sn y principal")
                .telefono("098254785")
                .clienteId("jlema")
                .contrasena("$2a$10$hash")
                .estado(true)
                .build();

        // Atributos propios de Cliente
        assertEquals("jlema", cliente.getClienteId());
        assertEquals("$2a$10$hash", cliente.getContrasena());
        assertTrue(cliente.getEstado());

        // Atributos heredados de Persona
        assertEquals(1L, cliente.getId());
        assertEquals("Jose Lema", cliente.getNombre());
        assertEquals(Genero.MASCULINO, cliente.getGenero());
        assertEquals(35, cliente.getEdad());
        assertEquals("0102030405", cliente.getIdentificacion());
        assertEquals("Otavalo sn y principal", cliente.getDireccion());
        assertEquals("098254785", cliente.getTelefono());
    }

    @Test
    @DisplayName("Un Cliente es un tipo de Persona (herencia)")
    void clienteDeberiaSerUnaPersona() {
        Cliente cliente = Cliente.builder().clienteId("jlema").build();

        assertInstanceOf(Persona.class, cliente);
    }
}
