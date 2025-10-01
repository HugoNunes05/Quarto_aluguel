package com.quarto.mode.domain.repository;

import com.quarto.mode.domain.model.Quarto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuartoRepository extends JpaRepository<Quarto, Long> {

    boolean existsByNumero(Integer numero);
}
