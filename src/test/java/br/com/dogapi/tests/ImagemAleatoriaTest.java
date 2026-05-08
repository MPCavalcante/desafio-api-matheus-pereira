package br.com.dogapi.tests;

import br.com.dogapi.base.BaseTest;
import br.com.dogapi.client.DogApiClient;
import br.com.dogapi.model.ImagemAleatoriaResponse;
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
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Dog API")
@Feature("Imagem aleatoria")
@DisplayName("Imagem aleatoria")
class ImagemAleatoriaTest extends BaseTest {

    private final DogApiClient dogApiClient = new DogApiClient();

    @Test
    @Story("Buscar imagem aleatoria")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Buscar imagem aleatória")
    void buscarImagemAleatoria() {
        var response = dogApiClient.buscarImagemAleatoria();
        var body = response.as(ImagemAleatoriaResponse.class);

        assertEquals(200, response.statusCode());
        assertEquals("success", body.getStatus());
        assertFalse(body.getMessage().isBlank());
        assertTrue(ValidadorUrl.isValida(body.getMessage()));
        assertTrue(body.getMessage().matches("^https?://.*"));
    }
}
