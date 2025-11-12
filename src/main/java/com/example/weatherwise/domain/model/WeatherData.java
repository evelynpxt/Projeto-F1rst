package com.example.weatherwise.domain.model;

public class WeatherData {
    private final double temperatureCelsius;
    private final double humidity;

    public WeatherData(double temperatureCelsius, double humidity) {
        this.temperatureCelsius = temperatureCelsius;
        this.humidity = humidity;
    }

    public double getTemperatureCelsius() {
        return temperatureCelsius;
    }

    public double getHumidity() {
        return humidity;
    }
}

