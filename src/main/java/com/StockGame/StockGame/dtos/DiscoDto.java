package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class DiscoDto {
    private Long discoId;
    private String capacidad;
    private String velocidad;
    private String formato;
    private Long tipoDiscoId;
    private Long marcaId;
    private Long tipoId;
}

