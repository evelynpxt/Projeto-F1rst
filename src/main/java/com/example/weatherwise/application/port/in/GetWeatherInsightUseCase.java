package com.example.weatherwise.application.port.in;

import com.example.weatherwise.domain.model.WeatherInsight;

public interface GetWeatherInsightUseCase {
    WeatherInsight getInsightFor(String city);
}

