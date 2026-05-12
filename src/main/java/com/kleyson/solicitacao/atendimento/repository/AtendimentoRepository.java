package com.kleyson.solicitacao.atendimento.repository;

import com.kleyson.solicitacao.atendimento.entity.Atendimento;
import com.kleyson.solicitacao.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AtendimentoRepository extends JpaRepository<Atendimento, UUID> {

    List<Atendimento> findByCliente(Usuario cliente);
    List<Atendimento> findByEstadoIn(List<String> estados);

}