package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@Table(name = "monitores")
@EqualsAndHashCode(callSuper = false)
public class MonitorDto extends ProductoDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long monitor_id;

    private int pulgadas;
    private int frecuencia;
    private String resolucion;
    private String panel;
    private String respuesta;
    private String conexion;
    @Column(nullable = true)
    private String curvatura;
    @Column(nullable = true)
    private String otras_caracteristicas;

    // FK a marcas
    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    // FK a tiposproductos
    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}
