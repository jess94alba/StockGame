package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tipos_refrigeracion")
public class TipoRefrigeracionDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tipo_refrigeracion_id;

    private String nombre; // Ej: Aire, Liquida AIO, Custom Loop
}

