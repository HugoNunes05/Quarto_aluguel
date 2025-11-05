package com.quarto.mode.domain.dto.quarto;

import java.math.BigDecimal;

public record QuartoResponseDTO(
        Long id,
        Integer numero,
        String tipo,
        BigDecimal precoDiaria
) {
}
