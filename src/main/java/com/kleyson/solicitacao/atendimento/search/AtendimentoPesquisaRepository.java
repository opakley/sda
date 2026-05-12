package com.kleyson.solicitacao.atendimento.search;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;
import java.util.UUID;

public interface AtendimentoPesquisaRepository
        extends ElasticsearchRepository<AtendimentoDocumento, UUID> {

    List<AtendimentoDocumento> findByTituloContainingOrDescricaoContaining(
            String titulo,
            String descricao
    );
}