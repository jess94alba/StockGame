package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "preciosproductos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PrecioProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long precioId;

    private int precioBase;
    private int porcentajeGanancia;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProducto tipo;
}
