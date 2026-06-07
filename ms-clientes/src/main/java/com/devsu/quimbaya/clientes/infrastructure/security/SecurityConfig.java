package com.devsu.quimbaya.clientes.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad: el microservicio actúa como <b>Resource Server</b>
 * OAuth2. Valida el JWT (firma, emisor y expiración) contra el JWKS del realm
 * de Keycloak indicado en {@code spring.security.oauth2.resourceserver.jwt.issuer-uri}.
 *
 * <ul>
 *   <li>API sin estado (STATELESS): no hay sesión; cada petición trae su token.</li>
 *   <li>CSRF deshabilitado: no aplica a una API REST con tokens.</li>
 *   <li>Endpoints públicos: actuator (health) y Swagger.</li>
 *   <li>El resto: requiere un token válido.</li>
 * </ul>
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           SecurityErrorResponder securityErrorResponder) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/actuator/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()
                        .anyRequest().authenticated())
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(Customizer.withDefaults())
                        .authenticationEntryPoint(securityErrorResponder)
                        .accessDeniedHandler(securityErrorResponder))
                // Errores de seguridad (401/403) con el formato ErrorResponse del API
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(securityErrorResponder)
                        .accessDeniedHandler(securityErrorResponder));
        return http.build();
    }
}
