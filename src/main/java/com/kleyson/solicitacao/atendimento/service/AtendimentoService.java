package com.kleyson.solicitacao.atendimento.service;

import com.kleyson.solicitacao.atendimento.dto.AtendimentoResponse;
import com.kleyson.solicitacao.atendimento.entity.Atendimento;
import com.kleyson.solicitacao.atendimento.enums.AtendimentoStatus;
import com.kleyson.solicitacao.atendimento.repository.AtendimentoRepository;
import com.kleyson.solicitacao.usuario.entity.Usuario;
import com.kleyson.solicitacao.usuario.repository.UsuarioRepository;
import com.kleyson.solicitacao.atendimento.dto.Step1Request;
import com.kleyson.solicitacao.atendimento.dto.Step2Request;
import com.kleyson.solicitacao.atendimento.dto.Step3Request;
import com.kleyson.solicitacao.atendimento.dto.ViaCepResponse;
import com.kleyson.solicitacao.atendimento.search.AtendimentoIndexacaoService;
import java.util.UUID;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ViaCepService viaCepService;
    private final AtendimentoIndexacaoService indexacaoService;

    public AtendimentoService(
            AtendimentoRepository atendimentoRepository,
            UsuarioRepository usuarioRepository,
            ViaCepService viaCepService,
            AtendimentoIndexacaoService indexacaoService
    ) {
        this.atendimentoRepository = atendimentoRepository;
        this.usuarioRepository = usuarioRepository;
        this.viaCepService = viaCepService;
        this.indexacaoService = indexacaoService;
    }

    public AtendimentoResponse criar(Authentication authentication) {

        String email = authentication.getName();

        Usuario cliente = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Atendimento atendimento = Atendimento.builder()
                .cliente(cliente)
                .status(AtendimentoStatus.DRAFT)
                .currentStep(0)
                .build();

        atendimentoRepository.save(atendimento);

        return AtendimentoResponse.fromEntity(atendimento);
    }
    public AtendimentoResponse salvarStep1(UUID id, Step1Request request, Authentication authentication) {

        Atendimento atendimento = atendimentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atendimento não encontrado"));

        String email = authentication.getName();

        if (!atendimento.getCliente().getEmail().equals(email)) {
            throw new RuntimeException("Você não pode editar este atendimento");
        }

        if (atendimento.getStatus() != AtendimentoStatus.DRAFT) {
            throw new RuntimeException("Só é possível editar atendimentos em rascunho");
        }

        atendimento.setTipoServico(request.tipoServico());
        atendimento.setTitulo(request.titulo().trim());
        atendimento.setDescricao(request.descricao().trim());
        atendimento.setCurrentStep(Math.max(atendimento.getCurrentStep(), 1));

        atendimentoRepository.save(atendimento);
        indexacaoService.indexar(atendimento);

        return AtendimentoResponse.fromEntity(atendimento);
    }
    public AtendimentoResponse salvarStep2(UUID id, Step2Request request, Authentication authentication) {

        Atendimento atendimento = atendimentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atendimento não encontrado"));

        String email = authentication.getName();

        if (!atendimento.getCliente().getEmail().equals(email)) {
            throw new RuntimeException("Você não pode editar este atendimento");
        }

        if (atendimento.getStatus() != AtendimentoStatus.DRAFT) {
            throw new RuntimeException("Só é possível editar atendimentos em rascunho");
        }

        if (request.numero() == null || request.numero().isBlank()) {
            throw new RuntimeException("Número é obrigatório");
        }

        ViaCepResponse endereco = viaCepService.buscarEnderecoPorCep(request.cep());

        atendimento.setCep(endereco.cep().replaceAll("\\D", ""));
        atendimento.setNumero(request.numero().trim());
        atendimento.setComplemento(request.complemento());

        atendimento.setRua(endereco.rua());
        atendimento.setBairro(endereco.bairro());
        atendimento.setCidade(endereco.cidade());
        atendimento.setEstado(endereco.estado());

        atendimento.setCurrentStep(Math.max(atendimento.getCurrentStep(), 2));

        atendimentoRepository.save(atendimento);
        indexacaoService.indexar(atendimento);

        return AtendimentoResponse.fromEntity(atendimento);
    }
    public AtendimentoResponse salvarStep3(UUID id, Step3Request request, Authentication authentication) {

        Atendimento atendimento = atendimentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atendimento não encontrado"));

        String email = authentication.getName();

        if (!atendimento.getCliente().getEmail().equals(email)) {
            throw new RuntimeException("Você não pode editar este atendimento");
        }

        if (atendimento.getStatus() != AtendimentoStatus.DRAFT) {
            throw new RuntimeException("Só é possível editar atendimentos em rascunho");
        }

        if (request.prioridade() == null) {
            throw new RuntimeException("Prioridade é obrigatória");
        }

        if (request.dataPreferencial() == null || request.dataPreferencial().isBefore(java.time.LocalDate.now())) {
            throw new RuntimeException("Data preferencial não pode estar no passado");
        }

        if (request.valorEstimado() == null || request.valorEstimado().compareTo(java.math.BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Valor estimado deve ser maior ou igual a zero");
        }

        if (!Boolean.TRUE.equals(request.termosAceitos())) {
            throw new RuntimeException("Os termos precisam ser aceitos");
        }

        if (
                request.prioridade() == com.kleyson.solicitacao.atendimento.enums.Prioridade.HIGH &&
                        request.valorEstimado().compareTo(new java.math.BigDecimal("100")) < 0
        ) {
            throw new RuntimeException("Para prioridade alta, o valor estimado deve ser maior ou igual a 100");
        }

        atendimento.setPrioridade(request.prioridade());
        atendimento.setDataPreferencial(request.dataPreferencial());
        atendimento.setValorEstimado(request.valorEstimado());
        atendimento.setTermosAceitos(request.termosAceitos());
        atendimento.setCurrentStep(3);

        atendimentoRepository.save(atendimento);
        indexacaoService.indexar(atendimento);

        return AtendimentoResponse.fromEntity(atendimento);
    }
    public AtendimentoResponse submit(UUID id, Authentication authentication) {

        Atendimento atendimento = atendimentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atendimento não encontrado"));

        String email = authentication.getName();

        if (!atendimento.getCliente().getEmail().equals(email)) {
            throw new RuntimeException("Você não pode enviar este atendimento");
        }

        if (atendimento.getStatus() != AtendimentoStatus.DRAFT) {
            throw new RuntimeException("Somente atendimentos em rascunho podem ser enviados");
        }

        validarSubmit(atendimento);

        atendimento.setStatus(AtendimentoStatus.SUBMITTED);
        atendimento.setEnviadoEm(java.time.LocalDateTime.now());

        atendimentoRepository.save(atendimento);
        indexacaoService.indexar(atendimento);

        return AtendimentoResponse.fromEntity(atendimento);
    }
    private void validarSubmit(Atendimento atendimento) {

        // STEP 1

        if (atendimento.getTipoServico() == null) {
            throw new RuntimeException("Tipo de serviço obrigatório");
        }

        if (
                atendimento.getTitulo() == null ||
                        atendimento.getTitulo().trim().length() < 3 ||
                        atendimento.getTitulo().trim().length() > 80
        ) {
            throw new RuntimeException("Título inválido");
        }

        if (
                atendimento.getDescricao() == null ||
                        atendimento.getDescricao().trim().length() < 20 ||
                        atendimento.getDescricao().trim().length() > 1000
        ) {
            throw new RuntimeException("Descrição inválida");
        }

        // STEP 2

        if (atendimento.getCep() == null) {
            throw new RuntimeException("CEP obrigatório");
        }

        if (atendimento.getRua() == null || atendimento.getRua().isBlank()) {
            throw new RuntimeException("Rua obrigatória");
        }

        if (atendimento.getBairro() == null || atendimento.getBairro().isBlank()) {
            throw new RuntimeException("Bairro obrigatório");
        }

        if (atendimento.getCidade() == null || atendimento.getCidade().isBlank()) {
            throw new RuntimeException("Cidade obrigatória");
        }

        if (atendimento.getEstado() == null || atendimento.getEstado().isBlank()) {
            throw new RuntimeException("Estado obrigatório");
        }

        if (atendimento.getNumero() == null || atendimento.getNumero().isBlank()) {
            throw new RuntimeException("Número obrigatório");
        }

        // STEP 3

        if (atendimento.getPrioridade() == null) {
            throw new RuntimeException("Prioridade obrigatória");
        }

        if (
                atendimento.getDataPreferencial() == null ||
                        atendimento.getDataPreferencial().isBefore(java.time.LocalDate.now())
        ) {
            throw new RuntimeException("Data preferencial inválida");
        }

        if (
                atendimento.getValorEstimado() == null ||
                        atendimento.getValorEstimado().compareTo(java.math.BigDecimal.ZERO) < 0
        ) {
            throw new RuntimeException("Valor estimado inválido");
        }

        if (!Boolean.TRUE.equals(atendimento.getTermosAceitos())) {
            throw new RuntimeException("Os termos devem ser aceitos");
        }

        if (
                atendimento.getPrioridade() == com.kleyson.solicitacao.atendimento.enums.Prioridade.HIGH &&
                        atendimento.getValorEstimado().compareTo(new java.math.BigDecimal("100")) < 0
        ) {
            throw new RuntimeException("Prioridade HIGH exige valor mínimo de 100");
        }

    }

}