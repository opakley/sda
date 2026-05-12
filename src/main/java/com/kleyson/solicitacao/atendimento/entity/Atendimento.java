package com.kleyson.solicitacao.atendimento.entity;

import com.kleyson.solicitacao.atendimento.enums.AtendimentoStatus;
import com.kleyson.solicitacao.atendimento.enums.Prioridade;
import com.kleyson.solicitacao.atendimento.enums.TipoServico;
import com.kleyson.solicitacao.usuario.entity.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "atendimentos")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Atendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id")
    private Usuario cliente;

    @Enumerated(EnumType.STRING)
    private AtendimentoStatus status;

    private Integer currentStep;

    // STEP 1

    @Enumerated(EnumType.STRING)
    private TipoServico tipoServico;

    private String titulo;

    @Column(length = 1000)
    private String descricao;

    // STEP 2

    private String cep;

    private String numero;

    private String complemento;

    private String rua;

    private String bairro;

    private String cidade;

    private String estado;

    // STEP 3

    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    private LocalDate dataPreferencial;

    private BigDecimal valorEstimado;

    private Boolean termosAceitos;

    // AUDITORIA

    private LocalDateTime criadoEm;

    private LocalDateTime atualizadoEm;

    private LocalDateTime enviadoEm;

    private LocalDateTime analisadoEm;

    @ManyToOne
    @JoinColumn(name = "analisado_por")
    private Usuario analisadoPor;

    @Column(length = 1000)
    private String comentarioAnalise;

    @PrePersist
    public void prePersist() {

        this.criadoEm = LocalDateTime.now();
        this.atualizadoEm = LocalDateTime.now();

        if (this.status == null) {
            this.status = AtendimentoStatus.DRAFT;
        }

        if (this.currentStep == null) {
            this.currentStep = 0;
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.atualizadoEm = LocalDateTime.now();
    }

}