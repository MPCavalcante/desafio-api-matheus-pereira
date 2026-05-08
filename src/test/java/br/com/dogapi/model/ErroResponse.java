package br.com.dogapi.model;

import lombok.Data;

@Data
public class ErroResponse {
    private String message;
    private String status;
    private Integer code;
}
