package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "potencias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Potencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long potenciaId;

    @Column(nullable = false)
    private int watts; // 500, 650...
}
