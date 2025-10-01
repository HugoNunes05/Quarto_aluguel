package com.quarto.mode.domain.repository;

import com.quarto.mode.domain.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.UUID;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    boolean existsByDataEntradaBeforeAndDataSaidaAfter(LocalDate dataSaida, LocalDate dataEntrada);

}
