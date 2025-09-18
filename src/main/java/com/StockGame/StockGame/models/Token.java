package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "tokens")
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long token_id;

    private String token;
    private String nitEmpresa;
    private String tipo; // "VENDEDOR" o "PROVEEDOR"
    private boolean usado = false;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private LocalDateTime fechaExpiracion; // opcional, si quieres expiración
}

