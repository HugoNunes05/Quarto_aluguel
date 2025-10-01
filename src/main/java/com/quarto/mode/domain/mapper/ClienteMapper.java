package com.quarto.mode.domain.mapper;

import com.quarto.mode.domain.dto.cliente.ClienteRequestDTO;
import com.quarto.mode.domain.dto.cliente.ClienteResponseDTO;
import com.quarto.mode.domain.model.Cliente;

public class ClienteMapper {

    public static ClienteResponseDTO toResponseDTO(Cliente cliente){
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getTelefone()
        );
    }

    public static Cliente toEntity(ClienteRequestDTO clienteRequestDTO){
        return new Cliente(
                null,
                clienteRequestDTO.nome(),
                clienteRequestDTO.email(),
                clienteRequestDTO.telefone()
        );
    }

}
