package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "rams")
public class RamDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ram_id;

    private String capacidad;
    private String velocidad;
    private String latencia;
    private String formato;
    private String voltaje;
    private String disipador;
    private String rgb;
    @Column(nullable = true)
    private String otras_caracteristicas;
    
    @ManyToOne
    @JoinColumn(name = "tipo_memoria_id")
    private TipoMemoriaDto tipoMemoria;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}