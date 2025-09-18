package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class DetallePedidoDto {
    private Long detalleId;
    private int cantidad;
    private Long pedidoId;
    private Long productoId;
    private Long tipoId;
}


