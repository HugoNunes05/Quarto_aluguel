package com.quarto.mode.domain.mapper;

import com.quarto.mode.domain.dto.cliente.ClienteRequestDTO;
import com.quarto.mode.domain.dto.cliente.ClienteResponseDTO;
import com.quarto.mode.domain.model.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    ClienteMapper INSTANCE = Mappers.getMapper(ClienteMapper.class);

    ClienteResponseDTO toResponseDTO(Cliente cliente);

    @Mapping(target = "id", ignore = true)
    Cliente toEntity(ClienteRequestDTO clienteRequestDTO);
}
