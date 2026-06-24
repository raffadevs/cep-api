package com.rafael.cepapi.service;

import com.rafael.cepapi.dto.ApiDTO.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class MoedaService {

    private final RestTemplate restTemplate;
    private static final String EXCHANGE_URL = "https://api.exchangerate-api.com/v4/latest/{base}";

    @Cacheable("taxas")
    public ExchangeRateResponse buscarTaxas(String moedaBase) {
        return restTemplate.getForObject(EXCHANGE_URL, ExchangeRateResponse.class, moedaBase.toUpperCase());
    }

    public ConversaoResponse converter(String de, String para, Double valor) {
        ExchangeRateResponse taxas = buscarTaxas(de);

        if (taxas == null || taxas.getRates() == null) {
            throw new RuntimeException("Não foi possível obter as taxas de câmbio.");
        }

        Double taxa = taxas.getRates().get(para.toUpperCase());
        if (taxa == null) {
            throw new RuntimeException("Moeda não suportada: " + para);
        }

        return ConversaoResponse.of(de.toUpperCase(), para.toUpperCase(), valor, taxa);
    }
}
