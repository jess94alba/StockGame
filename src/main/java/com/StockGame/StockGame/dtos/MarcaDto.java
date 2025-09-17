package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "marcas")
public class MarcaDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long marca_id;

    private String nombre;

}
