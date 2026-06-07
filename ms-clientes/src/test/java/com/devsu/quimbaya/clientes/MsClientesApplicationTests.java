package com.devsu.quimbaya.clientes;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Disabled("Levanta el contexto completo (Vault, Keycloak, BD). Se habilitará como "
        + "prueba de integración en F6 con Testcontainers y un perfil de test.")
@SpringBootTest
class MsClientesApplicationTests {

	@Test
	void contextLoads() {
	}

}
