package com.quarto.mode.domain.mapper;

import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoResponseDTO;
import com.quarto.mode.domain.model.Quarto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface QuartoMapper {

    QuartoMapper INSTANCE = Mappers.getMapper(QuartoMapper.class);

    QuartoResponseDTO toResponseDTO(Quarto quarto);

    @Mapping(target = "id", ignore = true)
    Quarto toEntity(QuartoRequestDTO quartoRequestDTO);

}
