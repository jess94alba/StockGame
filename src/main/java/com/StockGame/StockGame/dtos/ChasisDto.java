package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class ChasisDto {
    private Long chasisId;
    private String formato;
    private String puertosExternos;
    private int numeroVentiladores;
    private String otrasCaracteristicas;
    private Long marcaId;
    private Long tipoId;
}
