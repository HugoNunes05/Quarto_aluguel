package com.quarto.mode.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Quarto quarto;

    private LocalDate dataEntrada;

    private LocalDate dataSaida;

    private BigDecimal valorTotal;

    public Reserva(Long id, Cliente cliente, Quarto quarto, LocalDate dataEntrada, LocalDate dataSaida, BigDecimal valorTotal) {
        this.id = id;
        this.cliente = cliente;
        this.quarto = quarto;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.valorTotal = valorTotal;
    }

    public Reserva() {
    }
}
