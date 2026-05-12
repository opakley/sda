package com.kleyson.solicitacao.atendimento.dto;

import com.kleyson.solicitacao.atendimento.enums.Prioridade;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Step3Request(
        Prioridade prioridade,
        LocalDate dataPreferencial,
        BigDecimal valorEstimado,
        Boolean termosAceitos
) {
}