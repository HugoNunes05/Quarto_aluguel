package com.quarto.mode.domain.dto.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservaResponseDTO(
        Long id,
        Long clienteId,
        String nomeCliente,
        Long quartoId,
        Integer numeroQuarto,
        LocalDate dataEntrada,
        LocalDate dataSaida,
        BigDecimal valorTotal
) {
}
