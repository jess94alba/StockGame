package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "detallespedidos")
public class DetallePedidoDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long detalle_id;
    private int cantidad;

    // FK hacia pedido
    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private PedidoDto pedido;

    // FK hacia producto (puede ser tabla monitores, procesadores, etc.)
    @ManyToOne
    @JoinColumn(name = "producto_id")
    private ProductoDto producto;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}

