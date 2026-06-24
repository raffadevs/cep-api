# 🗺️ CEP & Moeda API — Spring Boot

API REST de integração com serviços externos: **consulta de CEP** via ViaCEP e **conversão de moedas** em tempo real via ExchangeRate API. Desenvolvida com Java 17 e Spring Boot 3.

---

## 🚀 Tecnologias

| Tecnologia | Uso |
|---|---|
| Java 17 | Linguagem |
| Spring Boot 3.2 | Framework |
| Spring Cache | Cache de requisições externas |
| RestTemplate | Consumo de APIs externas |
| Swagger UI | Documentação interativa |
| ViaCEP | API de CEP (gratuita) |
| ExchangeRate API | Taxas de câmbio (gratuita) |

---

## 📋 Funcionalidades

- ✅ Consulta de endereço completo por CEP
- ✅ Endereço formatado automaticamente
- ✅ Conversão entre qualquer moeda (BRL, USD, EUR, BTC...)
- ✅ Listagem de todas as taxas a partir de uma moeda base
- ✅ Cache de requisições para melhor performance
- ✅ Validação de CEP com mensagem de erro clara
- ✅ Documentação interativa com Swagger UI

---

## ▶️ Como executar

```bash
git clone https://github.com/raffadevs/cep-api.git
cd cep-api
./mvnw spring-boot:run
```

Acesse: `http://localhost:8080/swagger-ui.html`

---

## 🔁 Endpoints

### GET `/api/cep/{cep}`
Retorna o endereço completo a partir do CEP.

**Exemplo:** `GET /api/cep/01310100`

**Resposta:**
```json
{
  "cep": "01310-100",
  "logradouro": "Avenida Paulista",
  "bairro": "Bela Vista",
  "cidade": "São Paulo",
  "estado": "SP",
  "ddd": "11",
  "enderecoFormatado": "Avenida Paulista, Bela Vista - São Paulo/SP"
}
```

---

### GET `/api/moeda/converter?de=BRL&para=USD&valor=100`
Converte um valor entre moedas em tempo real.

**Resposta:**
```json
{
  "moedaOrigem": "BRL",
  "moedaDestino": "USD",
  "valorOriginal": 100.0,
  "valorConvertido": 19.85,
  "taxa": 0.1985,
  "resultado": "100.00 BRL = 19.85 USD"
}
```

---

### GET `/api/moeda/taxas/{base}`
Lista todas as taxas de câmbio a partir de uma moeda base.

**Exemplo:** `GET /api/moeda/taxas/BRL`

---

## 🏗️ Estrutura do Projeto

```
src/main/java/com/rafael/cepapi/
├── config/
│   └── AppConfig.java
├── controller/
│   └── IntegracaoController.java
├── dto/
│   └── ApiDTO.java
└── service/
    ├── CepService.java
    └── MoedaService.java
```

---

## 👤 Autor

**Rafael Martins** — Desenvolvedor Backend Java  
[Workana](https://www.workana.com) | [GitHub](https://github.com/raffadevs)
