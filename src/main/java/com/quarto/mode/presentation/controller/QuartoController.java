package com.quarto.mode.presentation.controller;

import com.quarto.mode.application.service.QuartoService;
import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    @Autowired
    QuartoService quartoService;

    //Cadastrar
    @PostMapping
    public ResponseEntity<QuartoResponseDTO> cadastrar(@RequestBody @Valid QuartoRequestDTO quarto){
        var body = quartoService.cadastrarQuarto(quarto);

        return ResponseEntity.created(URI.create("/quartos/" + body.numero())).body(body);
    }

    @GetMapping
    //Listar
    public ResponseEntity<List<QuartoResponseDTO>> listar(){

        List<QuartoResponseDTO> quarto = quartoService.listarQuarto();

        return ResponseEntity.ok(quarto);
    }

    //Busca por ID
    @GetMapping("/{id}")
    public ResponseEntity<QuartoResponseDTO> buscaPorId(@PathVariable Long id){
        var quarto = quartoService.buscarId(id);

        return ResponseEntity.ok(quarto);
    }

    //Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<QuartoResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid QuartoRequestDTO quarto){
        var atualizado = quartoService.editarQuarto(id, quarto);

        return ResponseEntity.ok(atualizado);
    }

    //Excluir
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        quartoService.excluirQuarto(id);
    }

}
