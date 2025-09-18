package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class BoardDto {
    private Long boardId;
    private String chipset;
    private String almacenamiento;
    private String expansion;
    private String puertosExternos;
    private String video;
    private String otrasCaracteristicas;
    private Long socketId;
    private Long tipoMemoriaId;
    private Long formatoId;
    private Long marcaId;
    private Long tipoId;
}
