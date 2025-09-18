package com.StockGame.StockGame.dtos;

import lombok.Data;
import java.util.Set;

@Data
public class TipoRefrigeracionDto {
    private Long tipoRefrigeracionId;
    private String nombre; // Ej: Aire, Líquida AIO, Custom Loop

    private Set<SocketDto> socketsCompatibles; // Relación con los DTOs de sockets
}
