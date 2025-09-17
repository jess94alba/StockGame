package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "chasis")
public class ChasisDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chasis_id;

    private String formato;
    private String puertosExternos;
    private int numeroVentiladores;
    @Column(nullable = true)
    private String otras_caracteristicas;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;

}