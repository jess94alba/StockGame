package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class TipoMemoriaDto {
    private Long tipoMemoriaId;
    private String nombre; // DDR4, DDR5, etc.
}
