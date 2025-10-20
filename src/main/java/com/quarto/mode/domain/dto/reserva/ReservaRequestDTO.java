package com.quarto.mode.domain.dto.reserva;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservaRequestDTO(
        @NotNull Long clienteId,
        @NotNull Long quartoId,
        @Future LocalDate dataEntrada,
        @Future LocalDate dataSaida
) {}
