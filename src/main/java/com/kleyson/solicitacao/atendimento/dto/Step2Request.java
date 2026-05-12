package com.kleyson.solicitacao.atendimento.dto;

public record Step2Request(
        String cep,
        String numero,
        String complemento
) {
}