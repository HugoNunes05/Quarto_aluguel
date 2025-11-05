package com.quarto.mode.domain.dto.quarto;

import java.math.BigDecimal;

public record QuartoRequestUpdateDTO(
        Integer numero,
        String tipo,
        BigDecimal precoDiaria
) {
}
