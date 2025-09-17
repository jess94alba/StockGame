package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "potencias")
public class PotenciaDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long potencia_id;

    private int watts; // Ejemplo: 500, 600, 750
}