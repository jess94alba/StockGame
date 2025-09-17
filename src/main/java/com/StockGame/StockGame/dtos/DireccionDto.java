package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "direcciones")
public class DireccionDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long direccion_id;

    private String direccion;
    private String ciudad;
    private String departamento;
    private String codigo_postal;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private UsuarioDto usuario;

}