package com.quarto.mode.domain.reserva;

import com.quarto.mode.domain.cliente.Cliente;
import com.quarto.mode.domain.cliente.ClienteMapper;
import com.quarto.mode.domain.quarto.Quarto;
import com.quarto.mode.domain.reserva.dto.ReservaRequestDTO;
import com.quarto.mode.domain.reserva.dto.ReservaResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    //Criar
    public ReservaResponseDTO criarReserva(Quarto quarto, Cliente cliente, Reserva reserva){
        if(reserva.getDataEntrada().isAfter(reserva.getDataSaida())){
            throw new RuntimeException("Data de chegada não pode ser maior que a de saida");
        }

        boolean indisponivel = reservaRepository.existsByDataEntradaBeforeAndDataSaidaAfter(reserva.getDataSaida(), reserva.getDataEntrada());

        if (indisponivel){
            throw new RuntimeException("Reserva indisponivel, já existe reserva nesse periodo!");
        }

        //Relacionamento
        reserva.setQuarto(quarto);
        reserva.setCliente(cliente);

        var salvo = reservaRepository.save(reserva);
        return ReservaMapper.toResponseDTO(salvo);
    }

    //Listar
    public List<ReservaResponseDTO> listarReservas(){
        List<Reserva> reservas = reservaRepository.findAll();
        return reservas.stream()
                .map(ReservaMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    //Busca por Id
    public ReservaResponseDTO buscarPorId(Long id){
        var result = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Id " + id + " não encontrado"));
        return ReservaMapper.toResponseDTO(result);
    }

    //Cancelar
    public void cancelarReserva(Long id){
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Id não encontrado!"));

        reservaRepository.delete(reserva);
    }
}
