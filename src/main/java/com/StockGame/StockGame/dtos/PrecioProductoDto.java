package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "preciosproductos")
public class PrecioProductoDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long precio_id;

    private int precio_base;
    private int porcentaje_ganancia;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private ProductoDto producto;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;

}