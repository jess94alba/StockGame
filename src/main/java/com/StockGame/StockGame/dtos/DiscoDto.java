package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "discos")
public class DiscoDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long disco_id;

    private String capacidad;
    private String velocidad;
    private String formato;
    private String otras_caracteristicas;
    
    @ManyToOne
    @JoinColumn(name = "tipo_disco_id")
    private TipoDiscoDto tipoDisco; // FK para validar compatibilidad

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}
