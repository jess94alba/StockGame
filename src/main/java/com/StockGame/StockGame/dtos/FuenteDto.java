package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "fuentes")
public class FuenteDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fuente_id;
  
    private String certificacion;
    private String modular;
    private String ventilador;
    private String protecciones;
    @Column(nullable = true)
    private String otras_caracteristicas;

    @ManyToOne
    @JoinColumn(name = "potencia_id")
    private PotenciaDto potencia;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}

