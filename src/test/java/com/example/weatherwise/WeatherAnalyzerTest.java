package com.example.weatherwise;

import com.example.weatherwise.domain.model.WeatherData;
import com.example.weatherwise.domain.service.WeatherAnalyzer;
import com.example.weatherwise.domain.model.WeatherInsight;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WeatherAnalyzerTest {

    @Test
    public void analyzeSunny() {
        WeatherAnalyzer analyzer = new WeatherAnalyzer();
        WeatherData data = new WeatherData(25.0, 40.0);
        WeatherInsight insight = analyzer.analyze(data);

        assertFalse(insight.isShouldCarryUmbrella());
        assertTrue(insight.getSummary().contains("Temp:"));
    }

    @Test
    public void analyzeRainy() {
        WeatherAnalyzer analyzer = new WeatherAnalyzer();
        WeatherData data = new WeatherData(12.0, 85.0);
        WeatherInsight insight = analyzer.analyze(data);

        assertTrue(insight.isShouldCarryUmbrella());
    }
}

