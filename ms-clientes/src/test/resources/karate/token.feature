@ignore
Feature: Obtener token de Keycloak (client_credentials)

  Scenario: login
    Given url keycloakTokenUrl
    And form field grant_type = 'client_credentials'
    And form field client_id = clientId
    And form field client_secret = clientSecret
    When method POST
    Then status 200
    * def token = response.access_token
