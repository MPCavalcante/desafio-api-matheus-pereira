package br.com.dogapi.client;

import br.com.dogapi.routes.DogApiRoutes;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DogApiClient {

    public Response listarRacas() {
        return given()
                .when()
                .get(DogApiRoutes.BREEDS_LIST_ALL)
                .then()
                .extract()
                .response();
    }

    public Response buscarImagensPorRaca(String breed) {
        return given()
                .pathParam("breed", breed)
                .when()
                .get(DogApiRoutes.BREED_IMAGES)
                .then()
                .extract()
                .response();
    }

    public Response buscarImagemAleatoria() {
        return given()
                .when()
                .get(DogApiRoutes.BREEDS_IMAGE_RANDOM)
                .then()
                .extract()
                .response();
    }
}
