package com.quarto.mode.application.service;

import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoRequestUpdateDTO;
import com.quarto.mode.domain.dto.quarto.QuartoResponseDTO;
import com.quarto.mode.domain.mapper.QuartoMapper;
import com.quarto.mode.domain.model.Quarto;
import com.quarto.mode.domain.repository.QuartoRepository;
import com.quarto.mode.infra.exception.quarto.QuartoJaCadastradoException;
import com.quarto.mode.infra.exception.quarto.QuartoNaoEncontrado;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class QuartoService {

    private final QuartoRepository quartoRepository;
    private final QuartoMapper quartoMapper;

    public QuartoService(QuartoRepository quartoRepository, QuartoMapper quartoMapper) {
        this.quartoRepository = quartoRepository;
        this.quartoMapper = quartoMapper;
    }

    public QuartoResponseDTO cadastrarQuarto(QuartoRequestDTO quarto) {
        log.info("Iniciando cadastro de cliente com numero={}", quarto.numero());

        if (quartoRepository.existsByNumero(quarto.numero())) {
            log.warn("Quarto existente com o número={}", quarto.numero());
            throw new QuartoJaCadastradoException("Quarto com numero " + quarto.numero() + " já existe!");
        }

        Quarto quartoEntity = quartoMapper.toEntity(quarto);
        Quarto quartoSalvo = quartoRepository.save(quartoEntity);
        log.info("Quarto cadastrado com sucesso! numero={}", quarto.numero());

        return quartoMapper.toResponseDTO(quartoSalvo);
    }

    public Page<QuartoResponseDTO> listarQuarto(Pageable pageable) {
        log.info("Listando todos quarto cadastrado");

        Page<Quarto> quartos = quartoRepository.findAll(pageable);
        log.info("Quartos listados: página {}, tamanho {}, total de elementos: {}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                quartos.getTotalElements());

        return quartos.map(quartoMapper::toResponseDTO);
    }

    public QuartoResponseDTO buscarId(Long id) {
        log.info("Busca de quarto com o id={}", id);

        var quarto = quartoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Quarto não encontrado com o id={}", id);
                    return new QuartoNaoEncontrado("Quarto com id " + id + " não encontrado");
                });
        return quartoMapper.toResponseDTO(quarto);
    }

    public QuartoResponseDTO editarQuarto(Long id, QuartoRequestUpdateDTO dados) {
        log.info("Editar quarto com id={}", id);

        var quarto = quartoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Quarto não encontrado com id={}", id);
                    return new QuartoNaoEncontrado("ID " + id + " do quarto não encontrado!");
                });

        if (dados.numero() != null) {
            quarto.setNumero(dados.numero());
        }

        if (dados.tipo() != null) {
            quarto.setTipo(dados.tipo());
        }

        if (dados.precoDiaria() != null) {
            quarto.setPrecoDiaria(dados.precoDiaria());
        }

        var quartoAtualizado = quartoRepository.save(quarto);
        log.info("Quarto salvo Com sucesso! id={}", quartoAtualizado);

        return quartoMapper.toResponseDTO(quartoAtualizado);
    }

    public void excluirQuarto(Long id) {
        log.info("Deletar quarto id={}", id);

        var quarto = quartoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Quarto não encontrado. id={}", id);
                    return new QuartoNaoEncontrado("Quarto com id " + id + " não encontrado");
                });
        quartoRepository.delete(quarto);
    }
}
