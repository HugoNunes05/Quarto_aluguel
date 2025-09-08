package com.quarto.mode.domain.cliente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String email,
        String telefone
) {}
