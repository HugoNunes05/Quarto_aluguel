package com.quarto.mode.domain.reserva.dto;

import com.quarto.mode.domain.cliente.Cliente;
import com.quarto.mode.domain.quarto.Quarto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservaResponseDTO(
        Cliente cliente,
        Quarto quarto,
        LocalDate dataEntrada,
        LocalDate dataSaida,
        BigDecimal valorTotal
) {
}
