package com.quarto.mode.application.service;

import com.quarto.mode.domain.dto.cliente.ClienteRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoResponseDTO;
import com.quarto.mode.domain.model.Cliente;
import com.quarto.mode.domain.repository.ClienteRepository;
import com.quarto.mode.domain.model.Quarto;
import com.quarto.mode.domain.repository.QuartoRepository;
import com.quarto.mode.domain.model.Reserva;
import com.quarto.mode.domain.mapper.ReservaMapper;
import com.quarto.mode.domain.repository.ReservaRepository;
import com.quarto.mode.domain.dto.reserva.ReservaRequestDTO;
import com.quarto.mode.domain.dto.reserva.ReservaResponseDTO;
import com.quarto.mode.infra.exception.cliente.ClienteRecursoNaoEncontrado;
import com.quarto.mode.infra.exception.quarto.QuartoNaoEncontrado;
import com.quarto.mode.infra.exception.reserva.ReservaErroNaData;
import com.quarto.mode.infra.exception.reserva.ReservaIndisponivel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private QuartoRepository quartoRepository;

    //Valor total
    public BigDecimal valorTotal(ReservaRequestDTO reserva, Quarto quarto){
        if (quarto.getPrecoDiaria() == null) {
            throw new IllegalStateException("O preço da diária do quarto está nulo.");
        }

        var entrada = reserva.dataEntrada();
        var saida = reserva.dataSaida();

        long dias = ChronoUnit.DAYS.between(entrada, saida);
        BigDecimal diasCv = BigDecimal.valueOf(dias);

        BigDecimal valorTotal = diasCv.multiply(quarto.getPrecoDiaria());

        return valorTotal;
    }

    //Criar
    public ReservaResponseDTO criarReserva(ReservaRequestDTO dto, Quarto quartoP){

        Quarto quarto = quartoRepository.findById(dto.quartoId())
                .orElseThrow(() -> new QuartoNaoEncontrado("Quarto não encontrado!"));

        Cliente cliente = clienteRepository.findById(dto.clienteId()).
                orElseThrow(() -> new ClienteRecursoNaoEncontrado("Cliente não encontrado"));

        BigDecimal valorT = valorTotal(dto, quarto);

        Reserva reserva = new Reserva();
        reserva.setDataEntrada(dto.dataEntrada());
        reserva.setDataSaida(dto.dataSaida());
        reserva.setQuarto(quarto);
        reserva.setCliente(cliente);
        reserva.setValorTotal(valorT);

        if (reserva.getDataEntrada().isAfter(reserva.getDataSaida())){
            throw new ReservaErroNaData("Data fora do periodo devido");
        }

        boolean indisponivel = reservaRepository.existsByDataEntradaBeforeAndDataSaidaAfter(reserva.getDataSaida(), reserva.getDataEntrada());

        if (indisponivel){
            throw new ReservaIndisponivel("Reserva indisponivel, já existe reserva nesse periodo!");
        }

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
