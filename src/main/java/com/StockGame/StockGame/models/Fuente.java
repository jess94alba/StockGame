package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fuentes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Fuente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fuenteId; // Usar camelCase para consistencia

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potencia_id", nullable = false)
    private Potencia potencia;

    @Column(nullable = false, length = 50)
    private String certificacion;

    @Column(nullable = false)
    private boolean modular;

    private String ventilador;
    private String protecciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_id", nullable = false)
    private TipoProducto tipo;
}


