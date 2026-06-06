package com.devsu.quimbaya.clientes;

import com.devsu.quimbaya.clientes.infrastructure.security.VaultTokenResolver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del microservicio ms-clientes.
 *
 * <p>Antes de iniciar el contexto, resuelve el token de Vault (login userpass)
 * para que Spring Cloud Vault pueda cargar los secretos de BD.</p>
 */
@SpringBootApplication
public class MsClientesApplication {

	public static void main(String[] args) {
		// Login userpass a Vault y publicación del token (system property)
		// antes de que arranque Spring y cargue la configuración.
		VaultTokenResolver.resolveAndSetToken();
		SpringApplication.run(MsClientesApplication.class, args);
	}

}
