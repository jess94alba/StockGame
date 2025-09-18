package com.StockGame.StockGame.dtos;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EnvioDto {
    private Long envioId;
    private LocalDateTime fechaEnvio;
    private String estadoEnvio;
    private Long pedidoId;
    private Long direccionId;
}
