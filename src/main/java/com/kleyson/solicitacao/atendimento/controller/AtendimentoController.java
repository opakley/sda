package com.kleyson.solicitacao.atendimento.controller;

import com.kleyson.solicitacao.atendimento.dto.AtendimentoResponse;
import com.kleyson.solicitacao.atendimento.service.AtendimentoService;
import com.kleyson.solicitacao.atendimento.dto.Step1Request;
import com.kleyson.solicitacao.atendimento.dto.Step2Request;
import com.kleyson.solicitacao.atendimento.dto.Step3Request;
import java.util.UUID;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/atendimentos")
public class AtendimentoController {

    private final AtendimentoService atendimentoService;

    public AtendimentoController(AtendimentoService atendimentoService) {
        this.atendimentoService = atendimentoService;
    }

    @PostMapping
    public AtendimentoResponse criar(Authentication authentication) {
        return atendimentoService.criar(authentication);
    }
    @PutMapping("/{id}/step1")
    public AtendimentoResponse salvarStep1(
            @PathVariable UUID id,
            @RequestBody Step1Request request,
            Authentication authentication
    ) {
        return atendimentoService.salvarStep1(id, request, authentication);
    }
    @PutMapping("/{id}/step2")
    public AtendimentoResponse salvarStep2(
            @PathVariable UUID id,
            @RequestBody Step2Request request,
            Authentication authentication
    ) {
        return atendimentoService.salvarStep2(id, request, authentication);
    }
    @PutMapping("/{id}/step3")
    public AtendimentoResponse salvarStep3(
            @PathVariable UUID id,
            @RequestBody Step3Request request,
            Authentication authentication
    ) {
        return atendimentoService.salvarStep3(id, request, authentication);
    }
    @PostMapping("/{id}/submit")
    public AtendimentoResponse submit(
            @PathVariable UUID id,
            Authentication authentication
    ) {
        return atendimentoService.submit(id, authentication);
    }
}