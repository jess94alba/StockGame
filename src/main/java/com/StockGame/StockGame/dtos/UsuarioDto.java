package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "usuarios")
public class UsuarioDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usuario_id;

    private String nombre;
    private String email;
    private String contrasena;
    private String rol;

    // Relación con pedidos
    @OneToMany(mappedBy = "usuario")
    private List<PedidoDto> pedidos;

    @OneToMany(mappedBy = "usuario")
    private List<DireccionDto> direcciones;
}

