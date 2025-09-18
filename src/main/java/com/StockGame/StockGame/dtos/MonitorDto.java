package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class MonitorDto {
    private Long monitorId;
    private int pulgadas;
    private int frecuencia;
    private String resolucion;
    private String panel;
    private String respuesta;
    private String conexion;
    private String curvatura;
    private String otrasCaracteristicas;
    private Long marcaId;
    private Long tipoId;
}
