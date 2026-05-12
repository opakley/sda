package com.kleyson.solicitacao.analista.dto;

import java.util.List;
import java.util.UUID;

public record CoberturaAnalistaRequest(
        UUID analistaId,
        List<String> estados
) {
}