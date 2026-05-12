package com.kleyson.solicitacao.atendimento.search;

import com.kleyson.solicitacao.atendimento.entity.Atendimento;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Document(indexName = "atendimentos")
public class AtendimentoDocumento {

    @Id
    private UUID id;

    private String titulo;

    private String descricao;

    private String status;

    private String estado;

    private String prioridade;

    public static AtendimentoDocumento fromEntity(Atendimento atendimento) {

        return AtendimentoDocumento.builder()
                .id(atendimento.getId())
                .titulo(atendimento.getTitulo())
                .descricao(atendimento.getDescricao())
                .status(atendimento.getStatus().name())
                .estado(atendimento.getEstado())
                .prioridade(
                        atendimento.getPrioridade() != null
                                ? atendimento.getPrioridade().name()
                                : null
                )
                .build();
    }
}