package com.kleyson.solicitacao.atendimento.dto;

import com.kleyson.solicitacao.atendimento.entity.Atendimento;

import java.util.UUID;

public record AtendimentoResponse(

        UUID id,
        String status,
        Integer currentStep

) {

    public static AtendimentoResponse fromEntity(Atendimento atendimento) {

        return new AtendimentoResponse(
                atendimento.getId(),
                atendimento.getStatus().name(),
                atendimento.getCurrentStep()
        );
    }

}