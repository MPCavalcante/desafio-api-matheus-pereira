package br.com.dogapi.routes;

public final class DogApiRoutes {

    private DogApiRoutes() {
    }

    public static final String BREEDS_LIST_ALL = "/breeds/list/all";
    public static final String BREED_IMAGES = "/breed/{breed}/images";
    public static final String BREEDS_IMAGE_RANDOM = "/breeds/image/random";
}
