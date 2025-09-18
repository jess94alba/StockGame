package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipos_disco")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoDisco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tipoDiscoId;

    private String nombre; // Ej: SATAIII, M.2 NVMe, M.2 SATA
}
