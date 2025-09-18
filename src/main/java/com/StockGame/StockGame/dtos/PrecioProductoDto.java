package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class PrecioProductoDto {
    private Long precioId;
    private int precioBase;
    private int porcentajeGanancia;
    private Long productoId;
    private Long tipoId;
}
