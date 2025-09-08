package com.quarto.mode.domain.reserva;

import com.quarto.mode.domain.quarto.Quarto;
import com.quarto.mode.domain.quarto.dto.QuartoRequestDTO;
import com.quarto.mode.domain.reserva.dto.ReservaRequestDTO;
import com.quarto.mode.domain.reserva.dto.ReservaResponseDTO;

public class ReservaMapper {

    public static ReservaResponseDTO toResponseDTO(Reserva reserva){
        return new ReservaResponseDTO(
                reserva.getCliente(),
                reserva.getQuarto(),
                reserva.getDataEntrada(),
                reserva.getDataSaida(),
                reserva.getValorTotal()
        );
    }

    public static Reserva toEntity(ReservaRequestDTO reservaRequestDTO){
        return new Reserva(
                null,
                reservaRequestDTO.cliente(),
                reservaRequestDTO.quarto(),
                reservaRequestDTO.dataEntrada(),
                reservaRequestDTO.dataSaida(),
                reservaRequestDTO.valorTotal()
        );
    }

}
