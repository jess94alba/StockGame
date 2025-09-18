package com.StockGame.StockGame.controllers;

import com.StockGame.StockGame.models.RoleName;
import com.StockGame.StockGame.models.Usuario;
import com.StockGame.StockGame.services.TokenService;
import com.StockGame.StockGame.services.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class RegistroController {
    private final UsuarioService usuarioService;
    private final TokenService tokenService;

    public RegistroController(UsuarioService usuarioService, TokenService tokenService) {
        this.usuarioService = usuarioService;
        this.tokenService = tokenService;
    }

    @PostMapping("/registro-cliente")
    public Usuario registroCliente(@RequestParam String nombre,
                                   @RequestParam String email,
                                   @RequestParam String password) {
        return usuarioService.createUsuario(nombre, email, password, Set.of(RoleName.CLIENTE));
    }

    @PostMapping("/registro-proveedor")
    public Usuario registroProveedor(@RequestParam String nombre,
                                     @RequestParam String email,
                                     @RequestParam String password,
                                     @RequestParam String nit,
                                     @RequestParam String token) {
        if (!tokenService.validarToken(token, nit, "PROVEEDOR")) {
            throw new RuntimeException("Token inválido o ya usado");
        }
        return usuarioService.createUsuario(nombre, email, password, Set.of(RoleName.PROVEEDOR));
    }

    @PostMapping("/registro-vendedor")
    public Usuario registroVendedor(@RequestParam String nombre,
                                    @RequestParam String email,
                                    @RequestParam String password,
                                    @RequestParam String nit,
                                    @RequestParam String token) {
        if (!tokenService.validarToken(token, nit, "VENDEDOR")) {
            throw new RuntimeException("Token inválido o ya usado");
        }
        return usuarioService.createUsuario(nombre, email, password, Set.of(RoleName.VENDEDOR));
    }
}
