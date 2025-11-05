package com.quarto.mode.infra.exception.reserva;

public class ReservaIndisponivel extends RuntimeException {
    public ReservaIndisponivel(String message) {
        super(message);
    }
}
