package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class TarjetaVideoDto {
    private Long tarjetaId;
    private String memoria;
    private String chipset;
    private String otrasCaracteristicas;
    private Long potenciaRequeridaId;
    private Long marcaId;
    private Long tipoId;
}
