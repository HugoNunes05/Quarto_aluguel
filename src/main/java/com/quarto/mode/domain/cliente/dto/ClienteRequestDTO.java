package com.quarto.mode.domain.cliente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClienteRequestDTO(
        @NotBlank String nome,
        @NotBlank @Email  String email,
        @NotBlank String telefone
) {}
