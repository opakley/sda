package com.kleyson.solicitacao.analista.controller;

import com.kleyson.solicitacao.analista.dto.DecisaoAnaliseRequest;
import com.kleyson.solicitacao.analista.service.AnalistaAtendimentoService;
import com.kleyson.solicitacao.atendimento.dto.AtendimentoResponse;
import com.kleyson.solicitacao.atendimento.search.AtendimentoDocumento;
import com.kleyson.solicitacao.atendimento.search.AtendimentoIndexacaoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.List;

@RestController
@RequestMapping("/analista/atendimentos")
public class AnalistaAtendimentoController {

    private final AnalistaAtendimentoService analistaAtendimentoService;
    private final AtendimentoIndexacaoService indexacaoService;

    public AnalistaAtendimentoController(
            AnalistaAtendimentoService analistaAtendimentoService,
            AtendimentoIndexacaoService indexacaoService
    ) {
        this.analistaAtendimentoService = analistaAtendimentoService;
        this.indexacaoService = indexacaoService;
    }

    @PreAuthorize("hasRole('ANALYST')")
    @PostMapping("/{id}/decidir")
    public AtendimentoResponse decidir(
            @PathVariable UUID id,
            @RequestBody DecisaoAnaliseRequest request,
            Authentication authentication
    ) {

        return analistaAtendimentoService.decidir(
                id,
                request,
                authentication
        );
    }
    @PreAuthorize("hasRole('ANALYST')")
    @GetMapping("/{id}")
    public AtendimentoResponse buscarPorId(
            @PathVariable UUID id,
            Authentication authentication
    ) {
        return analistaAtendimentoService.buscarPorId(id, authentication);
    }
    @PreAuthorize("hasRole('ANALYST')")
    @PostMapping("/{id}/iniciar")
    public AtendimentoResponse iniciarAnalise(
            @PathVariable UUID id,
            Authentication authentication
    ) {
        return analistaAtendimentoService.iniciarAnalise(id, authentication);
    }
    @PreAuthorize("hasRole('ANALYST')")
    @GetMapping
    public List<AtendimentoResponse> listar(Authentication authentication) {
        return analistaAtendimentoService.listarPorCobertura(authentication);
    }
    @PreAuthorize("hasRole('ANALYST')")
    @GetMapping("/buscar")
    public List<AtendimentoDocumento> buscar(
            @RequestParam String termo
    ) {
        return indexacaoService.buscar(termo);
    }
}