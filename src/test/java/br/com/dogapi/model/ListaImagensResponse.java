package br.com.dogapi.model;

import lombok.Data;

import java.util.List;

@Data
public class ListaImagensResponse {
    private List<String> message;
    private String status;
}
