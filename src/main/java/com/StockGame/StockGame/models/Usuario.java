package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usuario_id;

    private String nombre;
    private String email;
    private String contrasena;
    private String nitEmpresa;  // Solo para proveedores y vendedores

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "usuarios_roles",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id"))
    private Set<Rol> roles;

    @ManyToOne
    @JoinColumn(name = "token_id", nullable = true) // solo si usó un token
    private Token tokenUsado;
}

