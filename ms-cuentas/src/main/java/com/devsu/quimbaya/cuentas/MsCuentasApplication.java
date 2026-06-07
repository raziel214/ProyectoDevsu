package com.devsu.quimbaya.cuentas;

import com.devsu.quimbaya.cuentas.infrastructure.security.VaultTokenResolver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del microservicio ms-cuentas.
 *
 * <p>Antes de iniciar el contexto, resuelve el token de Vault (login userpass)
 * para que Spring Cloud Vault pueda cargar los secretos de BD.</p>
 */
@SpringBootApplication
public class MsCuentasApplication {

	public static void main(String[] args) {
		VaultTokenResolver.resolveAndSetToken();
		SpringApplication.run(MsCuentasApplication.class, args);
	}

}
