package com.quarto.mode.domain.mapper;

import com.quarto.mode.domain.dto.reserva.ReservaRequestDTO;
import com.quarto.mode.domain.dto.reserva.ReservaResponseDTO;
import com.quarto.mode.domain.model.Cliente;
import com.quarto.mode.domain.model.Quarto;
import com.quarto.mode.domain.model.Reserva;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring") //esse componenteModel é só pra poder usar o @Autowired?
public interface ReservaMapper {

    ClienteMapper INSTANCE = Mappers.getMapper(ClienteMapper.class);

    @Mapping(target = "clienteId", source = "cliente.id")
    @Mapping(target = "nomeCliente", source = "cliente.nome")
    @Mapping(target = "quartoId", source = "quarto.id")
    @Mapping(target = "numeroQuarto", source = "quarto.numero")
    ReservaResponseDTO toResponseDTO(Reserva reserva);

    @Mapping(target = "id", ignore = true)
    Reserva toEntity(ReservaRequestDTO reservaRequestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", source = "cliente")
    @Mapping(target = "quarto", source = "quarto")
    Reserva toEntity(ReservaRequestDTO reservaRequestDTO, Quarto quarto, Cliente cliente);
}
