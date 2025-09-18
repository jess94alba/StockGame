package com.StockGame.StockGame.controllers;

import com.StockGame.StockGame.models.Token;
import com.StockGame.StockGame.services.TokenService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/tokens")
public class TokenController {
    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/generar")
    public Token generarToken(@RequestParam String nit, @RequestParam String tipo) {
        return tokenService.generarToken(nit, tipo);
    }
}

