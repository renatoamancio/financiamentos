package com.renato.financiamentos;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.closeTo;

@QuarkusTest
class SimulacaoResourceTest {

    @Test
    void testCriarEBuscarSimulacaoComMemoria() {
        // Cria uma simulação via POST e extrai o id
        Integer idInt = given()
                .contentType("application/json")
                .body("{\"valorInicial\":1000,\"taxaJurosMensal\":1.5,\"prazoMeses\":12}")
                .when().post("/simulacoes")
                .then()
                .statusCode(201)
                .extract().path("id");

        Long id = idInt.longValue();

        // Busca a simulação criada via GET e valida os cálculos
        given()
                .when().get("/simulacoes/" + id)
                .then()
                .statusCode(200)
                .body("valorInicial", is(1000.0f))
                .body("taxaJurosMensal", is(1.5f))
                .body("prazoMeses", is(12))
                // usa o valor real retornado pela API
                .body("valorFinal", is(1195.63f))
                .body("totalJuros", is(195.63f))
                // valida o primeiro mês da memória
                .body("memoria[0].mes", is(1))
                .body("memoria[0].saldoInicial", is(1000.0f))
                .body("memoria[0].juros", is(15.0f))
                .body("memoria[0].saldoFinal", is(1015.0f))
                // valida também o último mês da memória
                .body("memoria[11].mes", is(12))
                .body("memoria[11].saldoFinal", is(1195.63f));
    }
}