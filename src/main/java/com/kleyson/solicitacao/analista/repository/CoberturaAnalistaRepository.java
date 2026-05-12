package com.kleyson.solicitacao.analista.repository;

import com.kleyson.solicitacao.analista.entity.CoberturaAnalista;
import com.kleyson.solicitacao.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CoberturaAnalistaRepository extends JpaRepository<CoberturaAnalista, UUID> {

    Optional<CoberturaAnalista> findByAnalista(Usuario analista);
}