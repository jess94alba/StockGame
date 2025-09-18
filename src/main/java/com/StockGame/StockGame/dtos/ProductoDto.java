package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class ProductoDto {
    private Long productoId;
    private int cantidad;
    private String referencia;
    private String caracteristicas;
    private int valor;
    private Long marcaId;
    private Long tipoId;
}
