package com.kleyson.solicitacao.usuario.dto;

import com.kleyson.solicitacao.usuario.enums.Role;

public record UsuarioRequest(

        String nome,
        String email,
        String senha,
        Role role

) {
}