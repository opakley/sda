package com.kleyson.solicitacao.atendimento.search;

import com.kleyson.solicitacao.atendimento.entity.Atendimento;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtendimentoIndexacaoService {

    private final AtendimentoPesquisaRepository pesquisaRepository;

    public AtendimentoIndexacaoService(
            AtendimentoPesquisaRepository pesquisaRepository
    ) {
        this.pesquisaRepository = pesquisaRepository;
    }

    public void indexar(Atendimento atendimento) {

        AtendimentoDocumento documento =
                AtendimentoDocumento.fromEntity(atendimento);

        pesquisaRepository.save(documento);
    }

    public List<AtendimentoDocumento> buscar(String termo) {

        return pesquisaRepository
                .findByTituloContainingOrDescricaoContaining(
                        termo,
                        termo
                );
    }
}