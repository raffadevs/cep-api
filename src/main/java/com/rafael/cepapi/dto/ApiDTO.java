package com.rafael.cepapi.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

public class ApiDTO {

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ViaCepResponse {
        private String cep;
        private String logradouro;
        private String complemento;
        private String bairro;
        private String localidade;
        private String uf;
        private String ibge;
        private String ddd;
        @JsonProperty("erro")
        private Boolean erro;
    }

    @Data
    public static class EnderecoResponse {
        private String cep;
        private String logradouro;
        private String bairro;
        private String cidade;
        private String estado;
        private String ddd;
        private String enderecoFormatado;

        public static EnderecoResponse from(ViaCepResponse v) {
            EnderecoResponse r = new EnderecoResponse();
            r.setCep(v.getCep());
            r.setLogradouro(v.getLogradouro());
            r.setBairro(v.getBairro());
            r.setCidade(v.getLocalidade());
            r.setEstado(v.getUf());
            r.setDdd(v.getDdd());
            r.setEnderecoFormatado(
                String.format("%s, %s - %s/%s", v.getLogradouro(), v.getBairro(), v.getLocalidade(), v.getUf())
            );
            return r;
        }
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ExchangeRateResponse {
        private String base;
        private java.util.Map<String, Double> rates;
    }

    @Data
    public static class ConversaoResponse {
        private String moedaOrigem;
        private String moedaDestino;
        private Double valorOriginal;
        private Double valorConvertido;
        private Double taxa;
        private String resultado;

        public static ConversaoResponse of(String de, String para, Double valor, Double taxa) {
            ConversaoResponse r = new ConversaoResponse();
            r.setMoedaOrigem(de);
            r.setMoedaDestino(para);
            r.setValorOriginal(valor);
            r.setTaxa(taxa);
            double convertido = Math.round(valor * taxa * 100.0) / 100.0;
            r.setValorConvertido(convertido);
            r.setResultado(String.format("%.2f %s = %.2f %s", valor, de, convertido, para));
            return r;
        }
    }
}
