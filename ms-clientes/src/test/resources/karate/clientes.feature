Feature: API de Clientes — pruebas E2E con Karate

  Background:
    * url clientesUrl
    # Dato único por ejecución para no chocar con clientes ya existentes
    * def unico = '' + java.lang.System.currentTimeMillis()
    * def nuevoCliente =
      """
      {
        "nombre": "Karate Tester",
        "genero": "OTRO",
        "edad": 30,
        "identificacion": "#(unico)",
        "direccion": "Calle Falsa 123",
        "telefono": "0999999999",
        "clienteId": "#('k' + unico)",
        "contrasena": "secret123",
        "estado": true
      }
      """

  Scenario: Crear un cliente y validar que la contraseña NO se expone
    Given path 'api/clientes'
    And header Authorization = 'Bearer ' + token
    And request nuevoCliente
    When method POST
    Then status 201
    And match response.nombre == 'Karate Tester'
    And match response.clienteId == 'k' + unico
    # Buena práctica de seguridad: el response NO trae la contraseña
    And match response.contrasena == '#notpresent'

  Scenario: Listar clientes con token válido
    Given path 'api/clientes'
    And header Authorization = 'Bearer ' + token
    When method GET
    Then status 200
    And match response == '#[_ >= 0]'

  Scenario: Sin token devuelve 401 (la seguridad protege el endpoint)
    Given path 'api/clientes'
    When method GET
    Then status 401
