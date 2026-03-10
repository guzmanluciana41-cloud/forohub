package com.alura.forohub.dto;

public record DatosTokenJWT(String token, String type) {
    public DatosTokenJWT(String token) {
        this(token, "Bearer");
    }
}
