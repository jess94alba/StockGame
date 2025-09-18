package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "discos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Disco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long discoId; // Nombres en camelCase para consistencia

    @ManyToOne
    @JoinColumn(name = "tipo_disco_id", nullable = false)
    private TipoDisco tipoDisco;

    private String capacidad;
    private String velocidad;
    private String formato;

    @ManyToOne
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id", nullable = false)
    private TipoProducto tipo;
}
