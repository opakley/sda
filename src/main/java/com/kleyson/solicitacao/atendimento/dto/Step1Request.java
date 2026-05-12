package com.kleyson.solicitacao.atendimento.dto;

import com.kleyson.solicitacao.atendimento.enums.TipoServico;

public record Step1Request(
        TipoServico tipoServico,
        String titulo,
        String descricao
) {
}