package com.kleyson.solicitacao.usuario.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

    @GetMapping("/cliente")
    public String cliente() {
        return "Área do CLIENT";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String admin() {
        return "Área do ADMIN";
    }

    @GetMapping("/quem-sou-eu")
    public String quemSouEu(Authentication authentication) {
        return "Usuário: " + authentication.getName()
                + " | Authorities: " + authentication.getAuthorities();
    }
}