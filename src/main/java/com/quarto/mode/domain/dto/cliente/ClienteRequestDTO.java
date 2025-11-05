package com.quarto.mode.domain.dto.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(
        @NotBlank(message = "O campo 'nome' não pode estar em branco!")
        String nome,
        @NotBlank(message = "O campo 'email' não pode estar em branco!")
        @Email(message = "O campo 'email' deve conter um endereço de e-mail válido")
        String email,
        @NotBlank(message = "O campo 'telefone' não pode estar em branco!")
        String telefone
) {
}
