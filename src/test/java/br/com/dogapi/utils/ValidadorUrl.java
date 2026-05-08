package br.com.dogapi.utils;

import java.net.URI;

public final class ValidadorUrl {

    private ValidadorUrl() {
    }

    public static boolean isValida(String url) {
        try {
            URI uri = URI.create(url);
            String scheme = uri.getScheme();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                    && uri.getHost() != null
                    && !uri.getHost().isBlank();
        } catch (Exception exception) {
            return false;
        }
    }
}
