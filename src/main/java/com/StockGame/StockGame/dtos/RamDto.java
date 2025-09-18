package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class RamDto {
    private Long ramId;
    private int capacidadGB;
    private String velocidad;
    private String latencia;
    private String formato;
    private String voltaje;
    private String disipador;
    private String rgb;
    private String otrasCaracteristicas;
    private Long tipoMemoriaId;
    private Long marcaId;
    private Long tipoId;
}
