package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class RefrigeracionDto {
    private Long refrigeracionId;
    private String tamanioRadiador;
    private String ventiladores;
    private String iluminacion;
    private String compatibilidadExtra;
    private String otrasCaracteristicas;
    private Long tipoRefrigeracionId;
    private Long socketCompatibleId;
    private Long marcaId;
    private Long tipoId;
}
