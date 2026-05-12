package com.kleyson.solicitacao.atendimento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ViaCepResponse(

        String cep,

        @JsonProperty("logradouro")
        String rua,

        @JsonProperty("bairro")
        String bairro,

        @JsonProperty("localidade")
        String cidade,

        @JsonProperty("uf")
        String estado,

        Boolean erro

) {
}