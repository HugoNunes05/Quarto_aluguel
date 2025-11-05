package com.quarto.mode.presentation.controller;

import com.quarto.mode.application.service.ReservaService;
import com.quarto.mode.domain.dto.reserva.ReservaRequestDTO;
import com.quarto.mode.domain.dto.reserva.ReservaResponseDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> criar(@RequestBody @Valid ReservaRequestDTO reserva) {
        log.info("Recebida a requisição de cadastro de reserva: {}", reserva);

        var salvarReserva = reservaService.criarReserva(reserva);
        log.info("Reserva cadastrado com sucesso, id: {}", salvarReserva.id());

        return ResponseEntity.created(URI.create("/reservas/" + salvarReserva.id())).body(salvarReserva);
    }

    @GetMapping
    public ResponseEntity<Page<ReservaResponseDTO>> listar(Pageable pageable) {
        log.info("Recebida a requisição para listar todos as reservas");

        Page<ReservaResponseDTO> reservas = reservaService.listarReservas(pageable);
        log.info("Quartos listados: página {}, tamanho {}, total de elementos: {}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                reservas.getTotalElements());

        return ResponseEntity.ok(reservas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> listarPorId(@PathVariable Long id) {
        log.info("Recebida a requisição para listar reserva pelo id:{}", id);

        var reservaProcurada = reservaService.buscarPorId(id);
        log.info("Cliente encontrado com sucesso id:{}", reservaProcurada.id());

        return ResponseEntity.ok(reservaProcurada);
    }

    //Cancelar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        log.info("Recebida a requisição para cancelar reserva id:{}", id);

        reservaService.cancelarReserva(id);
        log.info("Reserva cancelada com sucesso id:{}", id);
    }
}
