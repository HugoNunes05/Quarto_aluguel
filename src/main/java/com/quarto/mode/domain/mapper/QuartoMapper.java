package com.quarto.mode.domain.mapper;

import com.quarto.mode.domain.model.Quarto;
import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoResponseDTO;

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
