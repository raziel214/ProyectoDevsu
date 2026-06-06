package com.devsu.quimbaya.clientes.infrastructure.security;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * Resuelve un token de Vault mediante autenticación <b>userpass</b> ANTES de que
 * arranque Spring Boot, y lo deja en la system property
 * {@code spring.cloud.vault.token} para que Spring Cloud Vault lo use al cargar
 * la configuración.
 *
 * <p>Orden de resolución de credenciales (nunca hardcodeadas):</p>
 * <ol>
 *   <li>Variables de entorno (VAULT_USERPASS_USERNAME / VAULT_USERPASS_PASSWORD)</li>
 *   <li>System properties (vault.userpass.username / vault.userpass.password)</li>
 *   <li>application.yaml en el classpath</li>
 * </ol>
 *
 * <p>Patrón heredado del proyecto itilsupport, adaptado a ms-clientes.</p>
 */
public final class VaultTokenResolver {

    private VaultTokenResolver() {
    }

    public static void resolveAndSetToken() {
        String existingToken = System.getenv("SPRING_CLOUD_VAULT_TOKEN");
        if (existingToken != null && !existingToken.isEmpty()) {
            System.setProperty("spring.cloud.vault.token", existingToken);
            System.out.println("[VaultTokenResolver] Token tomado del entorno; se omite el login userpass.");
            return;
        }

        Properties appProps = loadApplicationProperties();

        String vaultUri = resolve("VAULT_URI", "spring.cloud.vault.uri", appProps, "http://localhost:8200");
        String username = resolve("VAULT_USERPASS_USERNAME", "vault.userpass.username", appProps, "devsu-reader");
        String password = resolve("VAULT_USERPASS_PASSWORD", "vault.userpass.password", appProps, null);

        if (password == null || password.isEmpty()) {
            throw new IllegalStateException(
                    "Falta la contraseña de Vault. Define VAULT_USERPASS_PASSWORD (env) "
                            + "o vault.userpass.password.");
        }

        String loginUrl = vaultUri + "/v1/auth/userpass/login/" + username;
        System.out.println("[VaultTokenResolver] Autenticando en Vault (" + vaultUri + ") como " + username + "...");

        try {
            URL url = new URL(loginUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            String jsonBody = "{\"password\": \"" + password + "\"}";
            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
            }

            if (conn.getResponseCode() != 200) {
                throw new IllegalStateException("Vault devolvió HTTP " + conn.getResponseCode());
            }

            StringBuilder response = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }

            String token = extractClientToken(response.toString());
            if (token == null || token.isEmpty()) {
                throw new IllegalStateException("No se pudo extraer client_token de la respuesta de Vault.");
            }

            System.setProperty("spring.cloud.vault.token", token);
            System.out.println("[VaultTokenResolver] Autenticación con Vault exitosa.");

        } catch (Exception e) {
            System.err.println("[VaultTokenResolver] ERROR autenticando con Vault: " + e.getMessage());
            throw new IllegalStateException("No se puede arrancar sin token de Vault", e);
        }
    }

    private static String resolve(String envKey, String propKey, Properties appProps, String fallback) {
        String value = System.getenv(envKey);
        if (value == null || value.isEmpty()) {
            value = System.getProperty(propKey);
        }
        if ((value == null || value.isEmpty()) && appProps != null) {
            value = appProps.getProperty(propKey);
        }
        return (value == null || value.isEmpty()) ? fallback : value;
    }

    private static Properties loadApplicationProperties() {
        Properties props = new Properties();
        try (InputStream in = VaultTokenResolver.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (Exception e) {
            System.err.println("[VaultTokenResolver] No se pudo leer application.properties: " + e.getMessage());
        }
        return props;
    }

    private static String extractClientToken(String json) {
        String key = "\"client_token\":\"";
        int start = json.indexOf(key);
        if (start == -1) {
            return null;
        }
        start += key.length();
        int end = json.indexOf("\"", start);
        return (end == -1) ? null : json.substring(start, end);
    }
}
