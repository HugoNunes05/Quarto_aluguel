package com.quarto.mode.presentation.controller;

import com.quarto.mode.application.service.QuartoService;
import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoRequestUpdateDTO;
import com.quarto.mode.domain.dto.quarto.QuartoResponseDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/quartos")
public class QuartoController {

    private final QuartoService quartoService;

    public QuartoController(QuartoService quartoService) {
        this.quartoService = quartoService;
    }

    @PostMapping
    public ResponseEntity<QuartoResponseDTO> cadastrar(@RequestBody @Valid QuartoRequestDTO quarto) {
        log.info("Recebida a requisição de cadastro do quarto: {}", quarto);

        var quartoCriado = quartoService.cadastrarQuarto(quarto);
        log.info("Quarto cadastrado com sucesso, número: {}", quartoCriado.numero());

        return ResponseEntity.created(URI.create("/quartos/" + quartoCriado.numero())).body(quartoCriado);
    }

    @GetMapping
    public ResponseEntity<Page<QuartoResponseDTO>> listar(Pageable pageable) {
        log.info("Recebida a requisição para listar todos os quartos");

        Page<QuartoResponseDTO> quartos = quartoService.listarQuarto(pageable);
        log.info("Quartos listados: página {}, tamanho {}, total de elementos: {}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                quartos.getTotalElements());

        return ResponseEntity.ok(quartos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuartoResponseDTO> buscaPorId(@PathVariable Long id) {
        log.info("Recebida a requisição para listar quarto pelo id:{}", id);

        var quartoProcurado = quartoService.buscarId(id);
        log.info("Quarto encontrado com sucesso, número:{}", quartoProcurado.numero());

        return ResponseEntity.ok(quartoProcurado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuartoResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid QuartoRequestUpdateDTO quarto) {
        log.info("Recebida a requisição para editar o quarto número:{} com os seguintes dados: {}", quarto.numero(), quarto);

        var quartoAtualizado = quartoService.editarQuarto(id, quarto);
        log.info("Quarto atualizado com sucesso número:{}", quartoAtualizado.numero());

        return ResponseEntity.ok(quartoAtualizado);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        log.info("Recebida a requisição para deletar quarto id:{}", id);

        quartoService.excluirQuarto(id);
        log.info("Quarto deletado com sucesso id:{}", id);
    }

}
