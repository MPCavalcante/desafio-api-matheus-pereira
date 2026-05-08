package br.com.dogapi.tests;

import br.com.dogapi.base.BaseTest;
import br.com.dogapi.client.DogApiClient;
import br.com.dogapi.model.ListaRacasResponse;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Dog API")
@Feature("Listagem de racas")
@DisplayName("Listagem de racas")
class ListaRacasTest extends BaseTest {

    private final DogApiClient dogApiClient = new DogApiClient();

    @Test
    @Story("Listar todas as racas")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Listar raças disponíveis")
    void deveListarTodasAsRacasComSucesso() {
        var response = dogApiClient.listarRacas();
        var body = response.as(ListaRacasResponse.class);

        assertEquals(200, response.statusCode());
        assertEquals("success", body.getStatus());
        assertNotNull(body.getMessage());
        assertFalse(body.getMessage().isEmpty());
        assertTrue(body.getMessage().containsKey("bulldog") || body.getMessage().containsKey("retriever"));
    }
}
