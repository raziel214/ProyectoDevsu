package com.devsu.quimbaya.clientes.karate;

import com.intuit.karate.junit5.Karate;

/**
 * Runner de las pruebas E2E de Karate. Se ejecuta junto al resto de tests
 * (JUnit 5) con {@code mvn test}.
 *
 * <p>⚠️ Son pruebas E2E: requieren la app (ms-clientes) y Keycloak corriendo,
 * ya que envían peticiones HTTP reales y obtienen un token de Keycloak.</p>
 */
class KarateClientesTest {

    @Karate.Test
    Karate testClientes() {
        return Karate.run("classpath:karate/clientes.feature");
    }
}
