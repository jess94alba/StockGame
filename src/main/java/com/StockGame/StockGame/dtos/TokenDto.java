package com.StockGame.StockGame.dtos;

import lombok.Data;

@Data
public class TokenDto {

    private Long tokenId; // En el DTO esto es para representar el campo token_id
    private String token;
    private String nitEmpresa;
    private String tipo; // "VENDEDOR" o "PROVEEDOR"
    private boolean usado;
    private String fechaCreacion; // Puedes formatear la fecha antes de enviarla (como String)
    private String fechaExpiracion; // Opcional, si decides usar expiración

}
