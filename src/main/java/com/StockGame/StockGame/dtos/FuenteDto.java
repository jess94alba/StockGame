package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class FuenteDto {
    private Long fuenteId;
    private String certificacion;
    private boolean modular;
    private String ventilador;
    private String protecciones;
    private Long potenciaId;
    private Long marcaId;
    private Long tipoId;
}
