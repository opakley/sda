package com.kleyson.solicitacao.analista.service;

import com.kleyson.solicitacao.analista.dto.DecisaoAnaliseRequest;
import com.kleyson.solicitacao.analista.entity.CoberturaAnalista;
import com.kleyson.solicitacao.analista.enums.DecisaoAnalise;
import com.kleyson.solicitacao.analista.repository.CoberturaAnalistaRepository;
import com.kleyson.solicitacao.atendimento.dto.AtendimentoResponse;
import com.kleyson.solicitacao.atendimento.entity.Atendimento;
import com.kleyson.solicitacao.atendimento.enums.AtendimentoStatus;
import com.kleyson.solicitacao.atendimento.repository.AtendimentoRepository;
import com.kleyson.solicitacao.atendimento.search.AtendimentoIndexacaoService;
import com.kleyson.solicitacao.usuario.entity.Usuario;
import com.kleyson.solicitacao.usuario.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AnalistaAtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CoberturaAnalistaRepository coberturaRepository;
    private final AtendimentoIndexacaoService indexacaoService;

    public AnalistaAtendimentoService(
            AtendimentoRepository atendimentoRepository,
            UsuarioRepository usuarioRepository,
            CoberturaAnalistaRepository coberturaRepository,
            AtendimentoIndexacaoService indexacaoService
    ) {
        this.atendimentoRepository = atendimentoRepository;
        this.usuarioRepository = usuarioRepository;
        this.coberturaRepository = coberturaRepository;
        this.indexacaoService = indexacaoService;
    }

    public AtendimentoResponse decidir(
            UUID atendimentoId,
            DecisaoAnaliseRequest request,
            Authentication authentication
    ) {
        Atendimento atendimento = atendimentoRepository.findById(atendimentoId)
                .orElseThrow(() -> new RuntimeException("Atendimento não encontrado"));

        Usuario analista = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Analista não encontrado"));

        CoberturaAnalista cobertura = coberturaRepository.findByAnalista(analista)
                .orElseThrow(() -> new RuntimeException("Cobertura não encontrada"));

        if (!cobertura.getEstados().contains(atendimento.getEstado())) {
            throw new RuntimeException("Você não pode analisar atendimentos deste estado");
        }

        if (
                atendimento.getStatus() != AtendimentoStatus.SUBMITTED &&
                        atendimento.getStatus() != AtendimentoStatus.IN_REVIEW
        ) {
            throw new RuntimeException("Atendimento não pode ser analisado");
        }

        if (request.comentario() == null || request.comentario().trim().length() < 10) {
            throw new RuntimeException("Comentário deve ter no mínimo 10 caracteres");
        }

        if (request.decisao() == DecisaoAnalise.APPROVE) {
            atendimento.setStatus(AtendimentoStatus.APPROVED);
        } else {
            atendimento.setStatus(AtendimentoStatus.REJECTED);
        }

        atendimento.setComentarioAnalise(request.comentario());
        atendimento.setAnalisadoPor(analista);
        atendimento.setAnalisadoEm(LocalDateTime.now());

        atendimentoRepository.save(atendimento);
        indexacaoService.indexar(atendimento);

        return AtendimentoResponse.fromEntity(atendimento);
    }

    public AtendimentoResponse buscarPorId(
            UUID atendimentoId,
            Authentication authentication
    ) {
        Atendimento atendimento = atendimentoRepository.findById(atendimentoId)
                .orElseThrow(() -> new RuntimeException("Atendimento não encontrado"));

        Usuario analista = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Analista não encontrado"));

        CoberturaAnalista cobertura = coberturaRepository.findByAnalista(analista)
                .orElseThrow(() -> new RuntimeException("Cobertura não encontrada"));

        if (!cobertura.getEstados().contains(atendimento.getEstado())) {
            throw new RuntimeException("Você não pode visualizar atendimentos deste estado");
        }

        return AtendimentoResponse.fromEntity(atendimento);
    }

    public AtendimentoResponse iniciarAnalise(
            UUID atendimentoId,
            Authentication authentication
    ) {
        Atendimento atendimento = atendimentoRepository.findById(atendimentoId)
                .orElseThrow(() -> new RuntimeException("Atendimento não encontrado"));

        Usuario analista = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Analista não encontrado"));

        CoberturaAnalista cobertura = coberturaRepository.findByAnalista(analista)
                .orElseThrow(() -> new RuntimeException("Cobertura não encontrada"));

        if (!cobertura.getEstados().contains(atendimento.getEstado())) {
            throw new RuntimeException("Você não pode iniciar análise deste estado");
        }

        if (atendimento.getStatus() != AtendimentoStatus.SUBMITTED) {
            throw new RuntimeException("Somente atendimentos SUBMITTED podem entrar em análise");
        }

        atendimento.setStatus(AtendimentoStatus.IN_REVIEW);

        atendimentoRepository.save(atendimento);
        indexacaoService.indexar(atendimento);

        return AtendimentoResponse.fromEntity(atendimento);
    }

    public List<AtendimentoResponse> listarPorCobertura(Authentication authentication) {
        Usuario analista = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Analista não encontrado"));

        CoberturaAnalista cobertura = coberturaRepository.findByAnalista(analista)
                .orElseThrow(() -> new RuntimeException("Cobertura não encontrada"));

        return atendimentoRepository.findByEstadoIn(cobertura.getEstados())
                .stream()
                .map(AtendimentoResponse::fromEntity)
                .toList();
    }
}