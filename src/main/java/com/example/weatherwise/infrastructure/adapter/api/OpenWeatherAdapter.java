package com.example.weatherwise.infrastructure.adapter.api;

import com.example.weatherwise.application.port.out.WeatherApiPort;
import com.example.weatherwise.domain.model.WeatherData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class OpenWeatherAdapter implements WeatherApiPort {

    private final WebClient webClient;
    private final String apiKey;

    public OpenWeatherAdapter(WebClient webClient, @Value("${openweather.apikey:}") String apiKey) {
        this.webClient = webClient;
        this.apiKey = apiKey;
    }

    @Override
    public WeatherData fetchWeather(String city) {
        // Nota: Implementação simples e síncrona para demonstração. Em produção, trate erros e use DTOs.
        var response = webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/data/2.5/weather")
                        .queryParam("q", city)
                        .queryParam("units", "metric")
                        .queryParam("appid", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(OpenWeatherResponse.class)
                .block();

        if (response == null || response.main == null) {
            return new WeatherData(0.0, 0.0);
        }

        return new WeatherData(response.main.temp, response.main.humidity);
    }

    // Classe interna para desserializar apenas o necessário
    static class OpenWeatherResponse {
        Main main;

        static class Main {
            double temp;
            double humidity;
        }
    }
}

