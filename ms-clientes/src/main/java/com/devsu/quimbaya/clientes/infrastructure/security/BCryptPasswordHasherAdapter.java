package com.devsu.quimbaya.clientes.infrastructure.security;

import com.devsu.quimbaya.clientes.application.port.out.PasswordHasherPort;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Adaptador de salida que implementa {@link PasswordHasherPort} con BCrypt.
 *
 * <p>BCrypt es un algoritmo de hashing lento y con salt incorporado, estándar
 * de la industria para contraseñas. El encoder es inmutable y thread-safe, por
 * lo que se reutiliza una sola instancia.</p>
 *
 * <p>Patrón Adapter: la aplicación solo conoce el puerto; aquí vive el detalle
 * técnico (Spring Security Crypto).</p>
 */
@Component
public class BCryptPasswordHasherAdapter implements PasswordHasherPort {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String hash(String rawPassword) {
        return encoder.encode(rawPassword);
    }
}
