package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipos_memoria")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoMemoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tipoMemoriaId;

    private String nombre; // DDR4, DDR5
}
