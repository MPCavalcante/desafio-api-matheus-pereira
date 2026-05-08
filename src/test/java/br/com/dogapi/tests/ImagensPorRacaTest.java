package br.com.dogapi.tests;

import br.com.dogapi.base.BaseTest;
import br.com.dogapi.client.DogApiClient;
import br.com.dogapi.model.ErroResponse;
import br.com.dogapi.model.ListaImagensResponse;
import br.com.dogapi.utils.ValidadorUrl;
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
@Feature("Imagens por raca")
@DisplayName("Imagens por raca")
class ImagensPorRacaTest extends BaseTest {

    private final DogApiClient dogApiClient = new DogApiClient();

    @Test
    @Story("Buscar imagens por raca valida")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Buscar imagens da raça hound")
    void deveRetornarImagensDeUmaRacaValida() {
        var response = dogApiClient.buscarImagensPorRaca("hound");
        var body = response.as(ListaImagensResponse.class);

        assertEquals(200, response.statusCode());
        assertEquals("success", body.getStatus());
        assertNotNull(body.getMessage());
        assertFalse(body.getMessage().isEmpty());
        assertTrue(body.getMessage().stream().allMatch(ValidadorUrl::isValida));
    }

    @Test
    @Story("Buscar imagens por raca invalida")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Buscar raça inexistente")
    void deveRetornarErroAoBuscarImagensDeUmaRacaInexistente() {
        var response = dogApiClient.buscarImagensPorRaca("racainexistente");
        var body = response.as(ErroResponse.class);

        assertTrue(response.statusCode() == 404 || response.statusCode() == 400);
        assertEquals("error", body.getStatus());
        assertNotNull(body.getMessage());
        assertFalse(body.getMessage().isBlank());
    }
}
