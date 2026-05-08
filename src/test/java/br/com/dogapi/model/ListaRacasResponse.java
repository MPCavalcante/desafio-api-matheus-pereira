package br.com.dogapi.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ListaRacasResponse {
    private Map<String, List<String>> message;
    private String status;
}
