package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tipos_disco")
public class TipoDiscoDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tipo_disco_id;

    private String nombre; // Ej: SATA III, M.2 NVMe, M.2 SATA
}

