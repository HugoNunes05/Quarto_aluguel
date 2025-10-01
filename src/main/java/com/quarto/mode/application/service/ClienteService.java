package com.quarto.mode.application.service;

import com.quarto.mode.domain.model.Cliente;
import com.quarto.mode.domain.mapper.ClienteMapper;
import com.quarto.mode.domain.repository.ClienteRepository;
import com.quarto.mode.domain.dto.cliente.ClienteRequestDTO;
import com.quarto.mode.domain.dto.cliente.ClienteResponseDTO;
import com.quarto.mode.infra.exception.cliente.ClienteJaCadastradoException;
import com.quarto.mode.infra.exception.cliente.ClienteRecursoNaoEncontrado;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    //Cadastrar clientes
    public ClienteResponseDTO cadastrarCliente(ClienteRequestDTO cliente){
        if(clienteRepository.existsByEmail(cliente.email())){
            throw new ClienteJaCadastradoException("Cliente já está cadastrado no sistema");
        }

        Cliente cl = ClienteMapper.toEntity(cliente); //converte o DTO para uma entidade para salvar no banco
        Cliente salvo = clienteRepository.save(cl);

        return ClienteMapper.toResponseDTO(salvo);
    }

    //Listar clientes
    public List<ClienteResponseDTO> listarCliente(){
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream()
                .map(ClienteMapper::toResponseDTO)
                .collect(Collectors.toList()); //Quando retorna uma lista de Clientes
    }

    //Buscar por ID
    public ClienteResponseDTO buscarClienteId(Long id){
        var cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteRecursoNaoEncontrado("Não esxiste cliente com esse id"));
        return ClienteMapper.toResponseDTO(cliente); //Quando retorna só um Cliente
    }

    // Editar
    @Transactional
    public ClienteResponseDTO editarCliente(Long id, ClienteRequestDTO dados) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente Não encontrado com o ID: " + id));

        if (dados.nome() != null) {
            cliente.setNome(dados.nome());
        }

        if (dados.email() != null) {
            cliente.setEmail(dados.email());
        }

        if (dados.telefone() != null) {
            cliente.setTelefone(dados.telefone());
        }

        var atualizado = clienteRepository.save(cliente);

        return ClienteMapper.toResponseDTO(atualizado); 
    }

    //Deletar
    public void deletarCliente(Long id){
        if (!clienteRepository.existsById(id)){
            throw new ClienteRecursoNaoEncontrado("Cliente com id " + id + " não encontrado");
        }
        clienteRepository.deleteById(id);
    }
}
