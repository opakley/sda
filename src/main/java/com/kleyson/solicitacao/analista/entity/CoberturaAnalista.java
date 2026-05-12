package com.kleyson.solicitacao.analista.entity;

import com.kleyson.solicitacao.usuario.entity.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "coberturas_analistas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CoberturaAnalista {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(optional = false)
    @JoinColumn(name = "analista_id", unique = true)
    private Usuario analista;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "cobertura_analista_estados",
            joinColumns = @JoinColumn(name = "cobertura_id")
    )
    @Column(name = "estado")
    private List<String> estados = new ArrayList<>();
}