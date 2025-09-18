package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.RoleName;
import com.StockGame.StockGame.models.Token;
import com.StockGame.StockGame.models.Usuario;
import com.StockGame.StockGame.repositories.TokenRepository;
import com.StockGame.StockGame.repositories.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final TokenRepository tokenRepository;
    private final BCryptPasswordEncoder encoder;

    public UsuarioService(UsuarioRepository usuarioRepository, TokenRepository tokenRepository, BCryptPasswordEncoder encoder) {
        this.usuarioRepository = usuarioRepository;
        this.tokenRepository = tokenRepository;
        this.encoder = encoder;
    }

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario createUsuario(String nombre, String email, String password, Set<RoleName> roles, String nit, String tokenStr) {
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setContrasena(encoder.encode(password));
        usuario.setRoles(usuario.getRoles());
        usuario.setNitEmpresa(nit);

        // si es proveedor o vendedor, validar token
        if (roles.contains(RoleName.PROVEEDOR) || roles.contains(RoleName.VENDEDOR)) {
            Token token = tokenRepository.findByTokenAndNitEmpresaAndTipoAndUsadoFalse(tokenStr, nit, roles.contains(RoleName.PROVEEDOR) ? "PROVEEDOR" : "VENDEDOR")
                    .orElseThrow(() -> new RuntimeException("Token inválido o ya usado"));
            token.setUsado(true);
            tokenRepository.save(token);
            usuario.setTokenUsado(token);
        }

        usuario.setRoles(roles);
        return usuarioRepository.save(usuario);
    }

    public Usuario updateUsuario(Long id, Usuario usuarioDetails) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.setNombre(usuarioDetails.getNombre());
        usuario.setEmail(usuarioDetails.getEmail());
        usuario.setNitEmpresa(usuarioDetails.getNitEmpresa());
        usuario.setRoles(usuarioDetails.getRoles());
        return usuarioRepository.save(usuario);
    }

    public void deleteUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
}
