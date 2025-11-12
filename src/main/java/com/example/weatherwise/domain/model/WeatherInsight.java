package com.example.weatherwise.domain.model;

public class WeatherInsight {
    private final String summary;
    private final boolean shouldCarryUmbrella;

    public WeatherInsight(String summary, boolean shouldCarryUmbrella) {
        this.summary = summary;
        this.shouldCarryUmbrella = shouldCarryUmbrella;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isShouldCarryUmbrella() {
        return shouldCarryUmbrella;
    }
}

