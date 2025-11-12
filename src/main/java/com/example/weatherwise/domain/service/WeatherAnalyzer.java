package com.example.weatherwise.domain.service;

import com.example.weatherwise.domain.model.WeatherData;
import com.example.weatherwise.domain.model.WeatherInsight;
import org.springframework.stereotype.Component;

@Component
public class WeatherAnalyzer {

    public WeatherInsight analyze(WeatherData data) {
        String summary = String.format("Temp: %.1f°C, Humidity: %.0f%%", data.getTemperatureCelsius(), data.getHumidity());
        boolean umbrella = data.getHumidity() > 75 || data.getTemperatureCelsius() < 0;
        return new WeatherInsight(summary, umbrella);
    }
}

