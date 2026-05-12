package com.kleyson.solicitacao.usuario.service;

import com.kleyson.solicitacao.usuario.entity.Usuario;
import com.kleyson.solicitacao.usuario.enums.Role;
import com.kleyson.solicitacao.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void criarUsuarioTeste() {

        Usuario usuario = new Usuario();

        usuario.setNome("Kleyson");
        usuario.setEmail("kleyson@email.com");
        usuario.setSenha("123456");
        usuario.setRole(Role.ADMIN);
        usuario.setAtivo(true);
        usuario.setCriadoEm(LocalDateTime.now());

        usuarioRepository.save(usuario);
    }
}