package com.quarto.mode.domain.mapper;

import com.quarto.mode.domain.model.Cliente;
import com.quarto.mode.domain.model.Quarto;
import com.quarto.mode.domain.model.Reserva;
import com.quarto.mode.domain.dto.reserva.ReservaRequestDTO;
import com.quarto.mode.domain.dto.reserva.ReservaResponseDTO;

public class ReservaMapper {

    public static ReservaResponseDTO toResponseDTO(Reserva reserva){
        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getCliente().getId(),
                reserva.getCliente().getNome(),
                reserva.getQuarto().getId(),
                reserva.getQuarto().getNumero(),
                reserva.getDataEntrada(),
                reserva.getDataSaida(),
                reserva.getValorTotal()
        );
    }

    public static Reserva toEntity(ReservaRequestDTO reservaRequestDTO, Cliente cliente, Quarto quarto){
        Reserva reserva = new Reserva();
        reserva.setCliente(cliente);
        reserva.setQuarto(quarto);
        reserva.setDataEntrada(reservaRequestDTO.dataEntrada());
        reserva.setDataSaida(reservaRequestDTO.dataSaida());
        return reserva;

    }

}
