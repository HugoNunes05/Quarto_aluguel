package com.quarto.mode.infra.exception.reserva;

public class ReservaNaoEncontrado extends RuntimeException {
    public ReservaNaoEncontrado(String message) {
        super(message);
    }
}
