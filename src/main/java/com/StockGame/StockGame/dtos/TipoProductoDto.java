package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tiposproductos")
public class TipoProductoDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tipo_id;
    private String nombre;
    
}