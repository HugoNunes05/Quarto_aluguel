package com.quarto.mode.domain.dto.reserva;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ReservaRequestDTO(
        @NotNull(message = "O campo 'clienteId' é obrigatório e não pode ser nulo!")
        Long clienteId,
        @NotNull(message = "O campo 'quartoId' é obrigatório e não pode ser nulo!")
        Long quartoId,
        @Future(message = "A data de entrada deve ser futura")
        LocalDate dataEntrada,
        @Future(message = "A data de saida deve ser futura")
        LocalDate dataSaida
) {
}
