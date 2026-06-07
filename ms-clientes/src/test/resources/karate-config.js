function fn() {
  var config = {
    // URL base de la API (sobreescribible con -Dkarate.clientesUrl=...)
    clientesUrl: karate.properties['karate.clientesUrl'] || 'http://localhost:8085',
    // Keycloak (realm internos-dev)
    keycloakTokenUrl: 'http://localhost:8081/realms/internos-dev/protocol/openid-connect/token',
    clientId: 'ms-clientes',
    clientSecret: 'HpjsoBwAiNgTmpgoH4SLgO6BOFmA7W2D'
  };

  // Login a Keycloak (client_credentials) UNA sola vez; el token queda en config.token
  var result = karate.callSingle('classpath:karate/token.feature', config);
  config.token = result.token;

  return config;
}
