package com.quarto.mode.domain.quarto;

import com.quarto.mode.domain.cliente.dto.ClienteRequestDTO;
import com.quarto.mode.domain.cliente.dto.ClienteResponseDTO;
import com.quarto.mode.domain.quarto.dto.QuartoRequestDTO;
import com.quarto.mode.domain.quarto.dto.QuartoResponseDTO;

public class QuartoMapper {

    public static QuartoResponseDTO toResponseDTO(Quarto quarto){
        return new QuartoResponseDTO(
                quarto.getNumero(),
                quarto.getTipo(),
                quarto.getPrecoDiaria()
        );
    }

    public static Quarto toEntity(QuartoRequestDTO quartoRequestDTO){
        return new Quarto(
                null,
                quartoRequestDTO.numero(),
                quartoRequestDTO.tipo(),
                quartoRequestDTO.precoDiaria()
        );
    }

}
