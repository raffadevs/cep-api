package com.rafael.cepapi.service;

import com.rafael.cepapi.dto.ApiDTO.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class CepService {

    private final RestTemplate restTemplate;
    private static final String VIACEP_URL = "https://viacep.com.br/ws/{cep}/json/";

    @Cacheable("ceps")
    public EnderecoResponse buscarCep(String cep) {
        String cepLimpo = cep.replaceAll("[^0-9]", "");

        if (cepLimpo.length() != 8) {
            throw new IllegalArgumentException("CEP inválido. Informe 8 dígitos.");
        }

        ViaCepResponse response = restTemplate.getForObject(VIACEP_URL, ViaCepResponse.class, cepLimpo);

        if (response == null || Boolean.TRUE.equals(response.getErro())) {
            throw new RuntimeException("CEP não encontrado: " + cep);
        }

        return EnderecoResponse.from(response);
    }
}
