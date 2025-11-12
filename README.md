# Projeto-F1rst
#  Weather Intelligence — Sistema de Inteligência Meteorológica

##  Visão Geral

**Weather Intelligence** é um sistema que integra **múltiplas APIs meteorológicas externas** (como OpenWeather e WeatherAPI) para gerar **insights climáticos processados e relevantes**, indo além da simples exibição de dados brutos.

O objetivo é fornecer previsões **agregadas, enriquecidas e acionáveis**, úteis para setores como:
- Agricultura (planejamento de irrigação e colheita)
- Logística (riscos de chuva e ventos fortes)
- Eventos ao ar livre (planejamento seguro)
- Cidades inteligentes (alertas e decisões baseadas em dados)

O sistema:
- Conecta-se a múltiplos provedores de clima;
- Consolida e analisa previsões;
- Calcula probabilidades de chuva, tendências de temperatura e índices de conforto térmico;
- Detecta anomalias e gera alertas configuráveis;
- Expõe uma API RESTful documentada via **Swagger/OpenAPI**.

---

##  Stack Tecnológica

| Categoria | Tecnologias |
|------------|--------------|
| **Framework principal** | Spring Boot (WebFlux) |
| **Integração HTTP** | WebClient |
| **Banco de dados** | H2 (local) / PostgreSQL (produção) |
| **Cache (opcional)** | Redis |
| **Build** | Maven |
| **Documentação** | SpringDoc OpenAPI / Swagger UI |
| **Testes** | JUnit 5, Mockito, Reactor Test |
| **Arquitetura** | Hexagonal (Ports & Adapters) |
| **Observabilidade** | Logback, Micrometer (opcional) |

---

##  Problema de Negócio

Apenas exibir dados de APIs meteorológicas não agrega valor real.  
O desafio aqui é **processar e analisar os dados obtidos**, entregando informações **já tratadas e prontas para decisão**.

**Exemplo:**  
Em vez de retornar "Temperatura: 25°C", o sistema fornece:  
> “Temperatura média de 25°C com tendência de alta, probabilidade de chuva de 68%, índice de conforto 72 (moderado).”

---

##  Arquitetura

O sistema adota **Arquitetura Hexagonal (Ports & Adapters)** para isolar as regras de negócio das dependências externas (APIs, banco, cache).

      +------------------------+
      |     Controllers        |  <- REST API (Inbound Adapter)
      +-----------+------------+
                  |
                  v
      +-----------+------------+
      |   Application Services  |  <- Casos de uso / Regras de negócio
      +-----------+------------+
                  |
      +-----------+------------+
      |    Domain Models        |  <- Entidades e lógica central
      +-----------+------------+
                  |
    +-------------+--------------+
    | External Providers (APIs)  |  <- Adapters Outbound (WebClient)
    | Database / Cache           |
    +----------------------------+

**Motivos da escolha:**
- Facilita testes unitários sem depender de rede;
- Troca simples de provedores climáticos;
- Reduz acoplamento e melhora manutenção.

---

##  Fluxo de Funcionamento

1. O usuário requisita previsões de uma cidade (`/api/v1/weather/insights?city=Campinas`);
2. O sistema consulta múltiplos provedores externos (OpenWeather, WeatherAPI);
3. Converte e normaliza os dados recebidos;
4. Agrega previsões ponderando a confiabilidade de cada fonte;
5. Calcula:
   - Probabilidade consolidada de chuva;
   - Índice de conforto térmico;
   - Tendência de temperatura;
   - Detecção de anomalias;
6. Retorna um **JSON consolidado e analítico**, pronto para uso.

---

##  Principais Endpoints

| Método | Endpoint | Descrição |
|---------|-----------|------------|
| `GET` | `/api/v1/weather/insights?city={city}&days={n}` | Retorna previsões agregadas e insights climáticos |
| `GET` | `/api/v1/weather/forecast?city={city}` | Previsão detalhada de um provedor específico |
| `GET` | `/api/v1/weather/history?city={city}` | Histórico armazenado de dados climáticos |
| `POST` | `/api/v1/alerts` | Cadastra regras de alerta personalizadas |
| `GET` | `/api/v1/health` | Health check do sistema |

 **Documentação OpenAPI:**  
[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

##  Algoritmos e Lógicas Principais

### 🔸 Agregação de previsões
```java
aggregatedTemp = Σ(weight_i * temp_i) / Σ(weight_i)

probRain = 1 - Π(1 - p_i)
z = (valorAtual - médiaHistórica) / desvioPadrão
com.example.weather
 ├─ application
 │   ├─ port
 │   │   ├─ in  → Interfaces de casos de uso
 │   │   └─ out → Interfaces para adapters externos
 │   └─ service → Implementação dos casos de uso
 ├─ domain
 │   └─ model  → Entidades e lógica central
 ├─ adapters
 │   ├─ inbound  → Controllers REST
 │   └─ outbound → Clients HTTP e Repositórios
 └─ config       → Beans e configuração geral
@Test
void shouldAggregateTemperaturesWithWeights() {
    double result = AggregationAlgorithm.weightedAverage(
        List.of(20.0, 22.0), List.of(0.4, 0.6)
    );
    assertEquals(21.2, result, 0.01);
}


OPENWEATHER_API_KEY=seu_token_aqui
WEATHERAPI_API_KEY=seu_token_aqui


mvn spring-boot:run

docker-compose up --build


curl "http://localhost:8080/api/v1/weather/insights?city=Campinas&days=3"


{
  "city": "Campinas",
  "generatedAt": "2025-11-12T10:12:00Z",
  "aggregatedTempC": 22.7,
  "probRainPercent": 68,
  "comfortIndex": 72,
  "trend": "stable",
  "anomalyScore": 0.4,
  "alerts": ["Risco moderado de chuva nas próximas 24h"]
}




```markdown
#  Weather Intelligence — Sistema de Inteligência Meteorológica

##  Visão Geral

**Weather Intelligence** é um sistema que integra **múltiplas APIs meteorológicas externas** (como OpenWeather e WeatherAPI) para gerar **insights climáticos processados e relevantes**, indo além da simples exibição de dados brutos.

O objetivo é fornecer previsões **agregadas, enriquecidas e acionáveis**, úteis para setores como:
- Agricultura (planejamento de irrigação e colheita)
- Logística (riscos de chuva e ventos fortes)
- Eventos ao ar livre (planejamento seguro)
- Cidades inteligentes (alertas e decisões baseadas em dados)

O sistema:
- Conecta-se a múltiplos provedores de clima;
- Consolida e analisa previsões;
- Calcula probabilidades de chuva, tendências de temperatura e índices de conforto térmico;
- Detecta anomalias e gera alertas configuráveis;
- Expõe uma API RESTful documentada via **Swagger/OpenAPI**.

---

##  Stack Tecnológica

| Categoria | Tecnologias |
|------------|--------------|
| **Framework principal** | Spring Boot (WebFlux) |
| **Integração HTTP** | WebClient |
| **Banco de dados** | H2 (local) / PostgreSQL (produção) |
| **Cache (opcional)** | Redis |
| **Build** | Maven |
| **Documentação** | SpringDoc OpenAPI / Swagger UI |
| **Testes** | JUnit 5, Mockito, Reactor Test |
| **Arquitetura** | Hexagonal (Ports & Adapters) |
| **Observabilidade** | Logback, Micrometer (opcional) |

---

##  Problema de Negócio

Apenas exibir dados de APIs meteorológicas não agrega valor real.  
O desafio aqui é **processar e analisar os dados obtidos**, entregando informações **já tratadas e prontas para decisão**.

**Exemplo:**  
Em vez de retornar "Temperatura: 25°C", o sistema fornece:  
> “Temperatura média de 25°C com tendência de alta, probabilidade de chuva de 68%, índice de conforto 72 (moderado).”

---

##  Arquitetura

O sistema adota **Arquitetura Hexagonal (Ports & Adapters)** para isolar as regras de negócio das dependências externas (APIs, banco, cache).

```

```
      +------------------------+
      |     Controllers        |  <- REST API (Inbound Adapter)
      +-----------+------------+
                  |
                  v
      +-----------+------------+
      |   Application Services  |  <- Casos de uso / Regras de negócio
      +-----------+------------+
                  |
      +-----------+------------+
      |    Domain Models        |  <- Entidades e lógica central
      +-----------+------------+
                  |
    +-------------+--------------+
    | External Providers (APIs)  |  <- Adapters Outbound (WebClient)
    | Database / Cache           |
    +----------------------------+
```

````

**Motivos da escolha:**
- Facilita testes unitários sem depender de rede;
- Troca simples de provedores climáticos;
- Reduz acoplamento e melhora manutenção.

---

##  Fluxo de Funcionamento

1. O usuário requisita previsões de uma cidade (`/api/v1/weather/insights?city=Campinas`);
2. O sistema consulta múltiplos provedores externos (OpenWeather, WeatherAPI);
3. Converte e normaliza os dados recebidos;
4. Agrega previsões ponderando a confiabilidade de cada fonte;
5. Calcula:
   - Probabilidade consolidada de chuva;
   - Índice de conforto térmico;
   - Tendência de temperatura;
   - Detecção de anomalias;
6. Retorna um **JSON consolidado e analítico**, pronto para uso.

---

##  Principais Endpoints

| Método | Endpoint | Descrição |
|---------|-----------|------------|
| `GET` | `/api/v1/weather/insights?city={city}&days={n}` | Retorna previsões agregadas e insights climáticos |
| `GET` | `/api/v1/weather/forecast?city={city}` | Previsão detalhada de um provedor específico |
| `GET` | `/api/v1/weather/history?city={city}` | Histórico armazenado de dados climáticos |
| `POST` | `/api/v1/alerts` | Cadastra regras de alerta personalizadas |
| `GET` | `/api/v1/health` | Health check do sistema |

 **Documentação OpenAPI:**  
[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

##  Algoritmos e Lógicas Principais

### 🔸 Agregação de previsões
```java
aggregatedTemp = Σ(weight_i * temp_i) / Σ(weight_i)
````

Cada provedor possui um peso de confiança configurável (ex.: OpenWeather = 0.6, WeatherAPI = 0.4).

### 🔸 Probabilidade consolidada de chuva

```java
probRain = 1 - Π(1 - p_i)
```

Combina probabilidades independentes das fontes.

### 🔸 Índice de conforto térmico

```java
comfort = 100 - (|temp - 21| * 2) - (humidity / 5) - (wind / 3)
```

Escala 0–100 (quanto maior, mais confortável).

### 🔸 Tendência de temperatura

* Calculada via **regressão linear simples** nas últimas 72h.
* Classificada como “subindo”, “caindo” ou “estável”.

### 🔸 Detecção de anomalias

* Baseada no **z-score**:

```java
z = (valorAtual - médiaHistórica) / desvioPadrão
```

|z| > 2 → anomalia.

---

##  Estrutura de Pacotes

```
com.example.weather
 ├─ application
 │   ├─ port
 │   │   ├─ in  → Interfaces de casos de uso
 │   │   └─ out → Interfaces para adapters externos
 │   └─ service → Implementação dos casos de uso
 ├─ domain
 │   └─ model  → Entidades e lógica central
 ├─ adapters
 │   ├─ inbound  → Controllers REST
 │   └─ outbound → Clients HTTP e Repositórios
 └─ config       → Beans e configuração geral
```

---

## 🧪 Estratégia de Testes

* **Unitários:**
  Testes dos algoritmos e mapeamentos (Mockito, JUnit 5).
* **Reativos:**
  Uso de `StepVerifier` para testar `Mono`/`Flux`.
* **Integração:**
  `@SpringBootTest` com banco H2 e `MockWebServer` (simula respostas das APIs).
* **Cobertura esperada:**

  > 80% ou mais nas camadas de domínio e serviço.

Exemplo de teste unitário:

```java
@Test
void shouldAggregateTemperaturesWithWeights() {
    double result = AggregationAlgorithm.weightedAverage(
        List.of(20.0, 22.0), List.of(0.4, 0.6)
    );
    assertEquals(21.2, result, 0.01);
}
```

---

## 🚀 Como Executar Localmente

### 1. Pré-requisitos

* Java 17+
* Maven 3.9+
* (opcional) Docker e Docker Compose

### 2. Configurar chaves de API

Crie um arquivo `.env` na raiz:

```
OPENWEATHER_API_KEY=seu_token_aqui
WEATHERAPI_API_KEY=seu_token_aqui
```

### 3. Executar o sistema

```bash
mvn spring-boot:run
```

Ou via Docker:

```bash
docker-compose up --build
```

### 4. Testar endpoint

```bash
curl "http://localhost:8080/api/v1/weather/insights?city=Campinas&days=3"
```

### 5. Exemplo de resposta

```json
{
  "city": "Campinas",
  "generatedAt": "2025-11-12T10:12:00Z",
  "aggregatedTempC": 22.7,
  "probRainPercent": 68,
  "comfortIndex": 72,
  "trend": "stable",
  "anomalyScore": 0.4,
  "alerts": ["Risco moderado de chuva nas próximas 24h"]
}
```

---

##  Variáveis de Ambiente

| Variável                 | Descrição                             |
| ------------------------ | ------------------------------------- |
| `OPENWEATHER_API_KEY`    | Chave da API OpenWeatherMap           |
| `WEATHERAPI_API_KEY`     | Chave da API WeatherAPI               |
| `SPRING_PROFILES_ACTIVE` | Perfil ativo (`local`, `dev`, `prod`) |

---

##  Decisões Técnicas e Trade-offs

* **WebFlux** escolhido por melhor performance em I/O intensivo;
* **Hexagonal Architecture** para testes isolados e fácil manutenção;
* **Redis** opcional para cachear respostas e evitar rate limit;
* **Weights configuráveis** para ajustar credibilidade de provedores;
* **Persistência simples (H2)** em dev para simplificar setup local.

---

##  Possíveis Extensões Futuras

* Suporte a mais APIs (AccuWeather, Meteomatics, NOAA);
* Regras de alerta configuráveis via DSL (Drools ou JSON);
* Dashboard web (React/Next.js);
* Exportação de relatórios em CSV/PDF;
* Machine Learning para previsão local baseada em histórico;
* Integração com mensageria (Kafka / RabbitMQ) para eventos em tempo real.

---

##  Métricas e Observabilidade

* `/actuator/health` — Health check
* `/actuator/metrics` — Métricas básicas de performance
* Logs estruturados com contexto (`city`, `provider`, `traceId`)

---



Desenvolvido por **Evelyn Silva **
Prova Técnica **Desenvolvedor Java**

📧 Contato: [evelynpxt@hotmail.com]
🔗 GitHub: [github.com/seuusuario/weather-intelligence]


# Weather Intelligence (Projeto de Provas Técnicas)

## Problema


## Arquitetura
- Hexagonal (Ports & Adapters)
- Spring Boot WebFlux
- H2 (dev), Redis (cache)
(Diagrama)

## Como rodar localmente
1. export OPENWEATHER_API_KEY=...
2. docker-compose up --build
3. acessar http://localhost:8080/swagger-ui.html

## Endpoints principais
- GET /api/v1/weather/insights?city=São Paulo&days=3
- GET /api/v1/weather/forecast?city=...

## Algoritmos e lógicas
- agregação ponderada
- probabilidade consolidada: 1 - Π(1 - p_i)
- comfort index: fórmula
- detecção de anomalias: z-score vs histórico

## Testes
- `mvn test` (unit + integration)
- Meta: cobertura > 80%

## Decisões técnicas
- Por que WebFlux? ... (justifique)
- Trade-offs: consistência vs frescor, taxa de chamadas a providers, custo de implantação.

## Próximos passos / melhorias
- integração com broker (Kafka) para eventos em tempo real
- UI dashboard com gráficos (recharts)
- modelo ML para previsão local



