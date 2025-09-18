package com.StockGame.StockGame.dtos;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PedidoDto {
    private Long pedidoId;
    private LocalDateTime fecha;
    private String estado;
    private Long usuarioId; 
    private List<Long> ensamblajeIds; 
    private List<Long> envioIds;
    private List<Long> detalleIds;
}
