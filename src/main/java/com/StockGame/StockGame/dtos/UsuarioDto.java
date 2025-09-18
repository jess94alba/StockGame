package com.StockGame.StockGame.dtos;

import com.StockGame.StockGame.models.RoleName;
import lombok.Data;
import java.util.Set;

@Data
public class UsuarioDto {
    private Long usuarioId;
    private String nombre;
    private String email;
    private String nitEmpresa;
    private Set<RoleName> roles;
    private String tokenUsado;
}