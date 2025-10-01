package com.quarto.mode.application.service;

import com.quarto.mode.domain.model.Quarto;
import com.quarto.mode.domain.mapper.QuartoMapper;
import com.quarto.mode.domain.repository.QuartoRepository;
import com.quarto.mode.domain.dto.quarto.QuartoRequestDTO;
import com.quarto.mode.domain.dto.quarto.QuartoResponseDTO;
import com.quarto.mode.infra.exception.quarto.QuartoJaCadastradoException;
import com.quarto.mode.infra.exception.quarto.QuartoNaoEncontrado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuartoService {

    @Autowired
    QuartoRepository quartoRepository;

    //Cadastrar
    public QuartoResponseDTO cadastrarQuarto(QuartoRequestDTO quarto){
        if(quartoRepository.existsByNumero(quarto.numero())){
            throw new QuartoJaCadastradoException("Quarto com numero " + quarto.numero() + " já existe!");
        }

        Quarto qua = QuartoMapper.toEntity(quarto);
        Quarto salvo = quartoRepository.save(qua);

        return QuartoMapper.toResponseDTO(salvo);
    }

    //Listar
    public List<QuartoResponseDTO> listarQuarto(){
        List<Quarto> quartos = quartoRepository.findAll();
        return quartos.stream()
                .map(QuartoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    //Busca por id
    public QuartoResponseDTO buscarId(Long id){
        var quarto = quartoRepository.findById(id)
                .orElseThrow(() -> new QuartoNaoEncontrado("Quarto com id " + id + " não encontrado"));

        return QuartoMapper.toResponseDTO(quarto);

    }

    //Atualizar
    public QuartoResponseDTO editarQuarto(Long id, QuartoRequestDTO dados) {
        var quarto = quartoRepository.findById(id)
                .orElseThrow(() -> new QuartoNaoEncontrado("ID " + id + " do quarto não encontrado!"));

        if (dados.numero() != null) {
            quarto.setNumero(dados.numero());
        }

        if (dados.tipo() != null) {
            quarto.setTipo(dados.tipo());
        }

        if (dados.precoDiaria() != null) {
            quarto.setPrecoDiaria(dados.precoDiaria());
        }

        var atualizado = quartoRepository.save(quarto);

        return QuartoMapper.toResponseDTO(atualizado);
    }

    //Excluir
    public void excluirQuarto(Long id){
        var quarto = quartoRepository.findById(id)
                .orElseThrow(() -> new QuartoNaoEncontrado("Quarto com id " + id + " não encontrado"));
        quartoRepository.delete(quarto);
    }
}
