package com.quarto.mode.presentation.controller;

import com.quarto.mode.application.service.ClienteService;
import com.quarto.mode.domain.dto.cliente.ClienteRequestDTO;
import com.quarto.mode.domain.dto.cliente.ClienteRequestUpdateDTO;
import com.quarto.mode.domain.dto.cliente.ClienteResponseDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> cadastrarCliente(@RequestBody @Valid ClienteRequestDTO dto) {
        log.info("Recebida a requisição de cadastro do cliente: {}", dto);

        var clienteCriado = clienteService.cadastrarCliente(dto);
        log.info("Cliente cadastrado com sucesso, id: {}", clienteCriado.id());

        return ResponseEntity.created(URI.create("/clientes/" + clienteCriado.id())).body(clienteCriado);
    }

    @GetMapping
    public ResponseEntity<Page<ClienteResponseDTO>> listar(Pageable pageable) {
        log.info("Recebida a requisição para listar todos os clientes");

        Page<ClienteResponseDTO> clientes = clienteService.listarCliente(pageable);
        log.info("Clientes listados: página {}, tamanho {}, total de elementos: {}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                clientes.getTotalElements());

        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> listarPorId(@PathVariable Long id) {
        log.info("Recebida a requisição para listar cliente pelo id:{}", id);

        var clienteProcurado = clienteService.buscarClienteId(id);
        log.info("Cliente encontrado com sucesso id:{}", clienteProcurado.id());

        return ResponseEntity.ok(clienteProcurado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> editar(@PathVariable Long id, @RequestBody @Valid ClienteRequestUpdateDTO dto) {
        log.info("Recebida a requisição para editar cliente id:{} com os seguintes dados: {}", id, dto);

        var clienteAtualizado = clienteService.editarCliente(id, dto);
        log.info("Cliente atualizado com sucesso id:{}", clienteAtualizado.id());

        return ResponseEntity.ok(clienteAtualizado);
    }

    //Deletar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        log.info("Recebida a requisição para deletar cliente id:{}", id);

        clienteService.deletarCliente(id);
        log.info("Cliente deletado com sucesso id:{}", id);
    }

}
