package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Token;
import com.StockGame.StockGame.repositories.TokenRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class TokenService {
    private final TokenRepository tokenRepository;

    public TokenService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    // ADMIN genera un token
    public Token generarToken(String nit, String tipo) {
        Token token = new Token();
        token.setToken(UUID.randomUUID().toString());
        token.setNitEmpresa(nit);
        token.setTipo(tipo);
        token.setFechaExpiracion(LocalDateTime.now().plusDays(7)); // 7 días de validez
        return tokenRepository.save(token);
    }

    // Validar token antes del registro
    public boolean validarToken(String token, String nit, String tipo) {
        Optional<Token> opt = tokenRepository.findByTokenAndNitEmpresaAndTipoAndUsadoFalse(token, nit, tipo);
        if (opt.isPresent()) {
            Token t = opt.get();
            t.setUsado(true); // marcar como usado para no reutilizarlo
            tokenRepository.save(t);
            return true;
        }
        return false;
    }
}

