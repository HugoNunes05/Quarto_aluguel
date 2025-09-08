package com.quarto.mode.domain.reserva;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    boolean existsByDataEntradaBeforeAndDataSaidaAfter(LocalDate dataSaida, LocalDate dataEntrada);

}
