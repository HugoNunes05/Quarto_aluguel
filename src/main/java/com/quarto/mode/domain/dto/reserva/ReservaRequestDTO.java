package com.quarto.mode.domain.dto.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservaRequestDTO(
        Long clienteId,
        Long quartoId,
        LocalDate dataEntrada,
        LocalDate dataSaida
) {}
