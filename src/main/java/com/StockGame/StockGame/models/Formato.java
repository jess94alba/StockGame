package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "formatos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Formato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long formatoId;  // Usar camelCase para consistencia con Java

    @Column(nullable = false, length = 50)
    private String nombre; // Ej: ATX, mATX, ITX
}
