package com.example.weatherwise.application.port.out;

import com.example.weatherwise.domain.model.WeatherData;

public interface WeatherApiPort {
    WeatherData fetchWeather(String city);
}

