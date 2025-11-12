package com.example.weatherwise.domain.service;

import com.example.weatherwise.application.port.in.GetWeatherInsightUseCase;
import com.example.weatherwise.interfaces.rest.WeatherController;

public class WeatherControllerImpl extends WeatherController {
    public WeatherControllerImpl(GetWeatherInsightUseCase getWeatherInsightUseCase) {
        super(getWeatherInsightUseCase);
    }
}
