package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class ProcesadorDto {
    private Long procesadorId;
    private String velocidad;
    private int nucleos;
    private int hilos;
    private String cache;
    private String graficaIntegrada;
    private String tecnologia;
    private String consumo;
    private String arquitectura;
    private String bus;
    private String otrasCaracteristicas;
    private Long socketId;
    private Long marcaId;
    private Long tipoId;
}
