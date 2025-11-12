package com.example.weatherwise.application.service;

import com.example.weatherwise.application.port.in.GetWeatherInsightUseCase;
import com.example.weatherwise.application.port.out.WeatherApiPort;
import com.example.weatherwise.domain.model.WeatherData;
import com.example.weatherwise.domain.model.WeatherInsight;
import com.example.weatherwise.domain.service.WeatherAnalyzer;
import org.springframework.stereotype.Service;

@Service
public class WeatherInsightService implements GetWeatherInsightUseCase {

    private final WeatherApiPort weatherApiPort;
    private final WeatherAnalyzer weatherAnalyzer;

    public WeatherInsightService(WeatherApiPort weatherApiPort, WeatherAnalyzer weatherAnalyzer) {
        this.weatherApiPort = weatherApiPort;
        this.weatherAnalyzer = weatherAnalyzer;
    }

    @Override
    public WeatherInsight getInsightFor(String city) {
        WeatherData data = weatherApiPort.fetchWeather(city);
        return weatherAnalyzer.analyze(data);
    }
}

