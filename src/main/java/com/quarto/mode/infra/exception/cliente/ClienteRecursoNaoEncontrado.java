package com.quarto.mode.infra.exception.cliente;

public class ClienteRecursoNaoEncontrado extends RuntimeException {
    public ClienteRecursoNaoEncontrado(String message) {
        super(message);
    }
}
