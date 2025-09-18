package com.StockGame.StockGame.controllers;

import com.StockGame.StockGame.dtos.TokenDto;
import com.StockGame.StockGame.dtos.UsuarioDto;
import com.StockGame.StockGame.mappers.TokenMapper;
import com.StockGame.StockGame.mappers.UsuarioMapper;
import com.StockGame.StockGame.models.Token;
import com.StockGame.StockGame.models.Usuario;
import com.StockGame.StockGame.services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private TokenMapper tokenMapper;

    @PostMapping("/usuarios")
    public UsuarioDto crearUsuario(@RequestBody UsuarioDto usuarioDto) {
        Usuario usuario = usuarioMapper.toEntity(usuarioDto);
        return usuarioMapper.toDto(adminService.crearUsuario(usuario));
    }

    @GetMapping("/usuarios")
    public List<UsuarioDto> listarUsuarios() {
        return usuarioMapper.toDtoList(adminService.listarUsuarios());
    }

    @DeleteMapping("/usuarios/{id}")
    public void eliminarUsuario(@PathVariable Long id) {
        adminService.eliminarUsuario(id);
    }

    @PostMapping("/tokens")
    public TokenDto generarToken(@RequestParam String nitEmpresa, @RequestParam String tipo) {
        Token token = adminService.generarToken(nitEmpresa, tipo);
        return tokenMapper.toDto(token);
    }
}
