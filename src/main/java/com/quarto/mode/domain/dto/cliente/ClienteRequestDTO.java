package com.quarto.mode.domain.dto.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(
        @NotBlank String nome,
        @NotBlank @Email  String email,
        @NotBlank String telefone
) {}
