package com.quarto.mode.domain.dto.quarto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record QuartoRequestDTO(
        @NotNull(message = "O campo 'numero' é obrigatório e não pode ser nulo!")
        Integer numero,
        @NotBlank(message = "O campo 'tipo' não pode ser nulo!")
        String tipo,
        @NotNull(message = "O campo 'precoDiaria' é obrigatório e não pode ser nulo!")
        BigDecimal precoDiaria
) {
}
