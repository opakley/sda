package com.kleyson.solicitacao.atendimento.service;

import com.kleyson.solicitacao.atendimento.dto.ViaCepResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ViaCepService {

    private final RestTemplate restTemplate = new RestTemplate();

    public ViaCepResponse buscarEnderecoPorCep(String cep) {

        String cepLimpo = cep.replaceAll("\\D", "");

        if (cepLimpo.length() != 8) {
            throw new RuntimeException("CEP inválido");
        }

        String url = "https://viacep.com.br/ws/" + cepLimpo + "/json/";

        ViaCepResponse response = restTemplate.getForObject(url, ViaCepResponse.class);

        if (response == null || Boolean.TRUE.equals(response.erro())) {
            throw new RuntimeException("CEP não encontrado");
        }

        return response;
    }
}