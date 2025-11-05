package com.quarto.mode.application.service;

import com.quarto.mode.domain.dto.reserva.ReservaRequestDTO;
import com.quarto.mode.domain.dto.reserva.ReservaResponseDTO;
import com.quarto.mode.domain.mapper.ReservaMapper;
import com.quarto.mode.domain.model.Cliente;
import com.quarto.mode.domain.model.Quarto;
import com.quarto.mode.domain.model.Reserva;
import com.quarto.mode.domain.repository.ClienteRepository;
import com.quarto.mode.domain.repository.QuartoRepository;
import com.quarto.mode.domain.repository.ReservaRepository;
import com.quarto.mode.infra.exception.cliente.ClienteRecursoNaoEncontrado;
import com.quarto.mode.infra.exception.quarto.QuartoNaoEncontrado;
import com.quarto.mode.infra.exception.reserva.ReservaErroNaData;
import com.quarto.mode.infra.exception.reserva.ReservaIndisponivel;
import com.quarto.mode.infra.exception.reserva.ReservaNaoEncontrado;
import com.quarto.mode.infra.exception.reserva.ReservaPrecoDiariaNulo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Slf4j
@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final QuartoRepository quartoRepository;
    private final ReservaMapper reservaMapper;


    public ReservaService(ReservaRepository reservaRepository,
                          ClienteRepository clienteRepository,
                          QuartoRepository quartoRepository,
                          ReservaMapper reservaMapper) {
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.quartoRepository = quartoRepository;
        this.reservaMapper = reservaMapper;
    }

    public ReservaResponseDTO criarReserva(ReservaRequestDTO dto) {
        log.info("Criando reserva para o cliente de id={}", dto.clienteId());

        Quarto quarto = quartoRepository.findById(dto.quartoId())
                .orElseThrow(() -> {
                    log.warn("Falha ao buscar quarto no método criarReserva: id={}", dto.quartoId());
                    return new QuartoNaoEncontrado("Quarto não encontrado com o id: " + dto.quartoId());
                });
        log.info("Quarto encontrado com sucesso: id={}", dto.quartoId());

        Cliente cliente = clienteRepository.findById(dto.clienteId()).
                orElseThrow(() -> {
                    log.warn("Falha ao buscar cliente no método criarReserva: id={}", dto.clienteId());
                    return new ClienteRecursoNaoEncontrado("Cliente não encontrado com o id: " + dto.clienteId());
                });
        log.info("Cliente encontrado com sucesso: id={}", dto.clienteId());

        BigDecimal total = valorTotal(dto, quarto);

        Reserva reserva = reservaMapper.toEntity(dto, quarto, cliente);
        reserva.setValorTotal(total);

        if (reserva.getDataEntrada().isAfter(reserva.getDataSaida())) {
            log.warn("Data de entrada posterior a data de saida. entrada={},saida={}",
                    reserva.getDataEntrada(), reserva.getDataSaida());
            throw new ReservaErroNaData("Data fora do periodo devido");
        }

        boolean indisponivel = reservaRepository.existsByDataEntradaBeforeAndDataSaidaAfter(
                reserva.getDataSaida(), reserva.getDataEntrada());

        if (indisponivel) {
            log.warn("Data de reserva indisponivel, já está reservado nessa data");
            throw new ReservaIndisponivel("Reserva indisponivel, já existe reserva nesse periodo!");
        }
        log.debug("quarto id={} disponivel para serva entre {} e {}",
                quarto.getId(), reserva.getDataEntrada(), reserva.getDataSaida());

        var reservaEntity = reservaRepository.save(reserva);
        log.info("Reserva criada com sucesso! id={}, valorTotal={}",
                reservaEntity.getId(), reservaEntity.getValorTotal());

        return reservaMapper.toResponseDTO(reservaEntity);
    }

    public Page<ReservaResponseDTO> listarReservas(Pageable pageable) {
        log.info("Listar todas reservas");

        Page<Reserva> reservas = reservaRepository.findAll(pageable);
        log.info("Quartos listados: página {}, tamanho {}, total de elementos: {}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                reservas.getTotalElements());

        return reservas.map(reservaMapper::toResponseDTO);
    }

    public ReservaResponseDTO buscarPorId(Long id) {
        log.info("Buscar reserva pelo id={}", id);

        var result = reservaRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Reserva não encontrada com o id={}", id);
                    return new ReservaNaoEncontrado("Id " + id + " não encontrado");
                });

        return reservaMapper.toResponseDTO(result);
    }

    public void cancelarReserva(Long id) {
        log.info("Cancelamenot da reserva, id: {}", id);

        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Reserva para cancelamento não encontrada com o id: {}", id);
                    return new ReservaNaoEncontrado("Id " + id + "não encontrado!");
                });

        reservaRepository.delete(reserva);
        log.info("Cancelamento concluido com sucesso, id: {}", id);
    }

    private BigDecimal valorTotal(ReservaRequestDTO reserva, Quarto quarto) {
        if (quarto.getPrecoDiaria() == null) {
            log.warn("Preço diaria invalido para a reserva do cliente com id: {}", reserva.clienteId());
            throw new ReservaPrecoDiariaNulo("O preço da diária do quarto está nulo.");
        }

        LocalDate dataEntrada = reserva.dataEntrada();
        LocalDate dataSaida = reserva.dataSaida();

        long dias = ChronoUnit.DAYS.between(dataEntrada, dataSaida);
        BigDecimal diasConvertido = BigDecimal.valueOf(dias);
        log.info("Valor total calculado com sucesso");

        return diasConvertido.multiply(quarto.getPrecoDiaria());
    }

}
