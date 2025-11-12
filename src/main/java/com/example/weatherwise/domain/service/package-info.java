package com.example.weatherwise.interfaces.rest;

import com.example.weatherwise.application.port.in.GetWeatherInsightUseCase;
import com.example.weatherwise.domain.model.WeatherInsight;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private final GetWeatherInsightUseCase getWeatherInsightUseCase;

    public WeatherController(GetWeatherInsightUseCase getWeatherInsightUseCase) {
        this.getWeatherInsightUseCase = getWeatherInsightUseCase;
    }

    @GetMapping("/insight")
    public ResponseEntity<WeatherInsight> getInsight(@RequestParam String city) {
        WeatherInsight insight = getWeatherInsightUseCase.getInsightFor(city);
        return ResponseEntity.ok(insight);
    }
}

