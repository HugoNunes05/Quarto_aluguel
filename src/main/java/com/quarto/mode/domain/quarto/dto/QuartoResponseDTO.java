package com.quarto.mode.domain.quarto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record QuartoResponseDTO(
        @NotNull Integer numero,
        @NotBlank String tipo,
        @NotNull BigDecimal precoDiaria
        ) {
}
