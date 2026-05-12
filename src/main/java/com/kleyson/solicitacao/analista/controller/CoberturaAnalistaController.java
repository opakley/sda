package com.kleyson.solicitacao.analista.controller;

import com.kleyson.solicitacao.analista.dto.CoberturaAnalistaRequest;
import com.kleyson.solicitacao.analista.entity.CoberturaAnalista;
import com.kleyson.solicitacao.analista.service.CoberturaAnalistaService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/analistas/coberturas")
public class CoberturaAnalistaController {

    private final CoberturaAnalistaService coberturaService;

    public CoberturaAnalistaController(CoberturaAnalistaService coberturaService) {
        this.coberturaService = coberturaService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public CoberturaAnalista configurar(@RequestBody CoberturaAnalistaRequest request) {
        return coberturaService.configurar(request);
    }
}