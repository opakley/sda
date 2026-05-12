package com.kleyson.solicitacao.auth.service;

import com.kleyson.solicitacao.auth.dto.RegisterRequest;
import com.kleyson.solicitacao.usuario.entity.Usuario;
import com.kleyson.solicitacao.usuario.enums.Role;
import com.kleyson.solicitacao.auth.dto.LoginRequest;
import com.kleyson.solicitacao.security.JwtService;
import com.kleyson.solicitacao.usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public void registrar(RegisterRequest request) {

        // verifica se email já existe
        if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email já está cadastrado.");
        }

        Usuario usuario = new Usuario();

        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());

        usuario.setSenha(
                passwordEncoder.encode(request.getSenha())
        );

        usuario.setRole(
                request.getRole() != null
                        ? request.getRole()
                        : Role.CLIENT
        );
        usuario.setAtivo(true);
        usuario.setCriadoEm(LocalDateTime.now());

        usuarioRepository.save(usuario);
    }
    public String login(LoginRequest request) {

        // procura usuário pelo email
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new IllegalArgumentException("Email ou senha inválidos.")
                );

        // comparação entre senhas
        boolean senhaCorreta = passwordEncoder.matches(
                request.getSenha(),
                usuario.getSenha()
        );

        if (!senhaCorreta) {
            throw new IllegalArgumentException("Email ou senha inválidos.");
        }

        return jwtService.gerarToken(usuario);
    }
}