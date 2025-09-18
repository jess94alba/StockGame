package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Token;
import com.StockGame.StockGame.models.Usuario;
import com.StockGame.StockGame.repositories.TokenRepository;
import com.StockGame.StockGame.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class AdminService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TokenRepository tokenRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Crear usuario
    public Usuario crearUsuario(Usuario usuario) {
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepository.save(usuario);
    }

    // Listar usuarios
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // Eliminar usuario
    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    // Generar token para vendedores o proveedores
    public Token generarToken(String nitEmpresa, String tipo) {
        Token token = new Token();
        token.setToken(UUID.randomUUID().toString());
        token.setNitEmpresa(nitEmpresa);
        token.setTipo(tipo);
        token.setUsado(false);
        return tokenRepository.save(token);
    }
}
