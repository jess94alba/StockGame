package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "formatos")
public class FormatoDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long formato_id;

    private String nombre; // ATX, MicroATX, ITX, etc.
}
