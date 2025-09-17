package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tipos_memoria")
public class TipoMemoriaDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tipo_memoria_id;

    private String nombre; // DDR4, DDR5, etc.
}
