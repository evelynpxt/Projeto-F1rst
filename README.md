# WeatherWise

Pequena aplicação Spring Boot que fornece "insights" meteorológicos a partir de uma API externa (OpenWeather).

Como rodar (Windows, cmd):

1. Defina a variável OPENWEATHER_APIKEY no `src/main/resources/application.yml` ou configure a propriedade `openweather.apikey`.
2. Compile e rode:

```cmd
mvn clean package
mvn spring-boot:run
```

Endpoints:
- GET /insight?city={city} -> Retorna um JSON com resumo e se deve levar guarda-chuva.

Testes:

```cmd
mvn test
```

