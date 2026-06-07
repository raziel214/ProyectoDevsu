package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import com.devsu.quimbaya.cuentas.domain.model.TipoCuenta;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Prueba del CONTRATO JSON de {@link CuentaRequest}: valida que el valor que
 * envía el cliente ("AHORROS", o en cualquier mayúscula/minúscula) deserializa
 * al enum correcto.
 *
 * <p>Es el tipo de prueba que atrapa <b>mismatches de terminología</b> en la
 * frontera JSON → enum — algo que los tests con la constante Java
 * ({@code TipoCuenta.AHORROS}) NO ven, porque se saltan la deserialización.</p>
 */
class CuentaRequestJsonTest {

    // Mismo comportamiento que configuramos en application.yaml
    // (spring.jackson.mapper.accept-case-insensitive-enums: true)
    private final ObjectMapper mapper = JsonMapper.builder()
            .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS)
            .build();

    @Test
    @DisplayName("'AHORROS' deserializa a TipoCuenta.AHORROS")
    void deserializaAhorros() throws Exception {
        String json = """
                {"numeroCuenta":"478758","tipoCuenta":"AHORROS","saldoInicial":2000,"estado":true,"clienteId":"CLI-001"}
                """;

        CuentaRequest req = mapper.readValue(json, CuentaRequest.class);

        assertEquals(TipoCuenta.AHORROS, req.tipoCuenta());
    }

    @Test
    @DisplayName("acepta el tipo en cualquier mayúscula/minúscula ('Ahorros')")
    void aceptaCualquierCase() throws Exception {
        String json = """
                {"numeroCuenta":"478758","tipoCuenta":"Ahorros","saldoInicial":2000,"estado":true,"clienteId":"CLI-001"}
                """;

        CuentaRequest req = mapper.readValue(json, CuentaRequest.class);

        assertEquals(TipoCuenta.AHORROS, req.tipoCuenta());
    }
}
