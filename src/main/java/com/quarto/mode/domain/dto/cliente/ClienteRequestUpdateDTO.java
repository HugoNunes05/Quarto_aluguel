package com.quarto.mode.domain.dto.cliente;

public record ClienteRequestUpdateDTO(
        String nome,
        String email,
        String telefone
) {
}
