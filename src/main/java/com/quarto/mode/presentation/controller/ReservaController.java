package com.quarto.mode.presentation.controller;

import com.quarto.mode.application.service.QuartoService;
import com.quarto.mode.application.service.ReservaService;
import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.reserva.ReservaRequestDTO;
import com.quarto.mode.domain.dto.reserva.ReservaResponseDTO;
import com.quarto.mode.domain.model.Quarto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> criar(@RequestBody @Valid ReservaRequestDTO reserva, Quarto quarto){
        var salvo = reservaService.criarReserva(reserva, quarto);

        return ResponseEntity.created(URI.create("/reservas/" + salvo.id())).body(salvo);
    }

    //Listar
    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> listar(){
        List<ReservaResponseDTO> lista = reservaService.listarReservas();

        return ResponseEntity.ok(lista);
    }

    //Buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> listarPorId(@PathVariable Long id){
        var reserva = reservaService.buscarPorId(id);

        return ResponseEntity.ok(reserva);
    }

    //Cancelar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        reservaService.cancelarReserva(id);
    }
}
