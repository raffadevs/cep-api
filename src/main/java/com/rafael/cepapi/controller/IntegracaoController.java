package com.rafael.cepapi.controller;

import com.rafael.cepapi.dto.ApiDTO.*;
import com.rafael.cepapi.service.CepService;
import com.rafael.cepapi.service.MoedaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class IntegracaoController {

    private final CepService cepService;
    private final MoedaService moedaService;

    @GetMapping("/cep/{cep}")
    @Tag(name = "CEP", description = "Consulta de endereço por CEP")
    @Operation(
        summary = "Buscar endereço por CEP",
        description = "Consulta o serviço ViaCEP e retorna o endereço completo formatado"
    )
    public ResponseEntity<EnderecoResponse> buscarCep(
            @Parameter(description = "CEP com ou sem hífen. Ex: 01310-100 ou 01310100")
            @PathVariable String cep) {
        return ResponseEntity.ok(cepService.buscarCep(cep));
    }

    @GetMapping("/moeda/converter")
    @Tag(name = "Moeda", description = "Conversão de moedas em tempo real")
    @Operation(
        summary = "Converter valor entre moedas",
        description = "Converte um valor de uma moeda para outra usando taxas de câmbio em tempo real"
    )
    public ResponseEntity<ConversaoResponse> converter(
            @Parameter(description = "Moeda de origem. Ex: BRL, USD, EUR") @RequestParam String de,
            @Parameter(description = "Moeda de destino. Ex: USD, EUR, BTC") @RequestParam String para,
            @Parameter(description = "Valor a ser convertido") @RequestParam Double valor) {
        return ResponseEntity.ok(moedaService.converter(de, para, valor));
    }

    @GetMapping("/moeda/taxas/{base}")
    @Tag(name = "Moeda", description = "Conversão de moedas em tempo real")
    @Operation(
        summary = "Listar taxas de câmbio",
        description = "Retorna todas as taxas de câmbio a partir de uma moeda base"
    )
    public ResponseEntity<ExchangeRateResponse> taxas(
            @Parameter(description = "Moeda base. Ex: BRL, USD, EUR") @PathVariable String base) {
        return ResponseEntity.ok(moedaService.buscarTaxas(base));
    }
}
