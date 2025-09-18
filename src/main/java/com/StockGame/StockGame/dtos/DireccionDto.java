package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class DireccionDto {
    private Long direccionId;
    private String direccion;
    private String ciudad;
    private String departamento;
    private String codigoPostal;
    private Long usuarioId; // Solo enviamos el ID, no la relación completa
}
