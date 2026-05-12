package com.kleyson.solicitacao.analista.dto;

import com.kleyson.solicitacao.analista.enums.DecisaoAnalise;

public record DecisaoAnaliseRequest(

        DecisaoAnalise decisao,
        String comentario

) {
}