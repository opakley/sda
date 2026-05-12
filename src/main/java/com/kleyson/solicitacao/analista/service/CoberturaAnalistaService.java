package com.kleyson.solicitacao.analista.service;

import com.kleyson.solicitacao.analista.dto.CoberturaAnalistaRequest;
import com.kleyson.solicitacao.analista.entity.CoberturaAnalista;
import com.kleyson.solicitacao.analista.repository.CoberturaAnalistaRepository;
import com.kleyson.solicitacao.usuario.entity.Usuario;
import com.kleyson.solicitacao.usuario.enums.Role;
import com.kleyson.solicitacao.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoberturaAnalistaService {

    private final CoberturaAnalistaRepository coberturaRepository;
    private final UsuarioRepository usuarioRepository;

    public CoberturaAnalistaService(
            CoberturaAnalistaRepository coberturaRepository,
            UsuarioRepository usuarioRepository
    ) {
        this.coberturaRepository = coberturaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public CoberturaAnalista configurar(CoberturaAnalistaRequest request) {

        Usuario analista = usuarioRepository.findById(request.analistaId())
                .orElseThrow(() -> new RuntimeException("Analista não encontrado"));

        if (analista.getRole() != Role.ANALYST) {
            throw new RuntimeException("Usuário informado não é ANALYST");
        }

        List<String> estadosNormalizados = request.estados()
                .stream()
                .map(String::trim)
                .map(String::toUpperCase)
                .distinct()
                .toList();

        CoberturaAnalista cobertura = coberturaRepository.findByAnalista(analista)
                .orElse(
                        CoberturaAnalista.builder()
                                .analista(analista)
                                .build()
                );

        cobertura.setEstados(estadosNormalizados);

        return coberturaRepository.save(cobertura);
    }
}