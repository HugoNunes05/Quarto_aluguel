package com.quarto.mode.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Entity
@Table(name = "quartos")
public class Quarto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Integer numero;

    private String tipo;

    private BigDecimal precoDiaria;

    public Quarto(Long id, Integer numero, String tipo, BigDecimal precoDiaria) {
        this.id = id;
        this.numero = numero;
        this.tipo = tipo;
        this.precoDiaria = precoDiaria;
    }

    public Quarto() {
    }
}
