package com.StockGame.StockGame.dtos;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EnsamblajeDto {
    private Long ensamblajeId;
    private LocalDateTime fechaEnsamblaje;
    private String estado;
    private Long pedidoId;
}
