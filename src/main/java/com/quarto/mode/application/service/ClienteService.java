package com.quarto.mode.application.service;

import com.quarto.mode.domain.dto.cliente.ClienteRequestDTO;
import com.quarto.mode.domain.dto.cliente.ClienteRequestUpdateDTO;
import com.quarto.mode.domain.dto.cliente.ClienteResponseDTO;
import com.quarto.mode.domain.mapper.ClienteMapper;
import com.quarto.mode.domain.model.Cliente;
import com.quarto.mode.domain.repository.ClienteRepository;
import com.quarto.mode.infra.exception.cliente.ClienteJaCadastradoException;
import com.quarto.mode.infra.exception.cliente.ClienteRecursoNaoEncontrado;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteService(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    public ClienteResponseDTO cadastrarCliente(ClienteRequestDTO cliente) {
        log.info("Iniciando cadastro de cliente com email={}", cliente.email());

        if (clienteRepository.existsByEmail(cliente.email())) {
            log.warn("Tentativa de cadastrar cliente já existente. Email={}", cliente.email());
            throw new ClienteJaCadastradoException("Cliente já está cadastrado no sistema");
        }

        Cliente clienteEntity = clienteMapper.toEntity(cliente);
        Cliente clienteSalvo = clienteRepository.save(clienteEntity);
        log.info("Cliente cadastrado com sucesso. id={}", clienteSalvo.getId());

        return clienteMapper.toResponseDTO(clienteSalvo);
    }

    public Page<ClienteResponseDTO> listarCliente(Pageable pageable) {
        log.info("Listando todos os clientes cadastrado");

        Page<Cliente> clientes = clienteRepository.findAll(pageable);
        log.info("Clientes listados: página {}, tamanho {}, total de elementos: {}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                clientes.getTotalElements());

        return clientes.map(clienteMapper::toResponseDTO);
    }

    public ClienteResponseDTO buscarClienteId(Long id) {
        log.info("Buscar cliente pelo id={}", id);
        var cliente = clienteRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Cliente não encontrado com o id={}", id);
                    return new ClienteRecursoNaoEncontrado("Não esxiste cliente com o id: " + id);
                });
        return clienteMapper.toResponseDTO(cliente);
    }

    @Transactional
    public ClienteResponseDTO editarCliente(Long id, ClienteRequestUpdateDTO dados) {
        log.info("Editar cliente com id={}", id);

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Cliente não encontrado pelo id={}", id);
                    return new ClienteRecursoNaoEncontrado("Cliente Não encontrado com o ID: " + id);
                });

        if (dados.nome() != null) {
            cliente.setNome(dados.nome());
        }
        if (dados.email() != null) {
            cliente.setEmail(dados.email());
        }
        if (dados.telefone() != null) {
            cliente.setTelefone(dados.telefone());
        }

        var clienteAtualizado = clienteRepository.save(cliente);
        log.info("Cliente atualizado com sucesso! id={}", clienteAtualizado.getId());

        return clienteMapper.toResponseDTO(clienteAtualizado);
    }

    public void deletarCliente(Long id) {
        log.info("Deletar cliente com o id={}", id);

        if (!clienteRepository.existsById(id)) {
            log.warn("Cliente inexistente com id={}", id);
            throw new ClienteRecursoNaoEncontrado("Cliente com id " + id + " não encontrado");
        }

        clienteRepository.deleteById(id);
        log.info("Cliente deletado com sucesso. id={}", id);
    }
}
