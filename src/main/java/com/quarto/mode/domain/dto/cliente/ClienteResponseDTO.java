package com.quarto.mode.domain.dto.cliente;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String email,
        String telefone
) {
}
