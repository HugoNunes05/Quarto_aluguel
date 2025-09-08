package com.quarto.mode.domain.quarto;

import org.springframework.data.jpa.repository.JpaRepository;

public interface QuartoRepository extends JpaRepository<Quarto, Long> {

    boolean existsByNumero(Integer numero);
}
