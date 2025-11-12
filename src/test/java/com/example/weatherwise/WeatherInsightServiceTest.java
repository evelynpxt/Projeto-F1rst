package com.example.weatherwise;

import com.example.weatherwise.application.service.WeatherInsightService;
import com.example.weatherwise.application.port.out.WeatherApiPort;
import com.example.weatherwise.domain.model.WeatherData;
import com.example.weatherwise.domain.service.WeatherAnalyzer;
import com.example.weatherwise.domain.model.WeatherInsight;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class WeatherInsightServiceTest {

    @Test
    public void serviceReturnsInsight() {
        WeatherApiPort apiPort = mock(WeatherApiPort.class);
        when(apiPort.fetchWeather("Lisbon")).thenReturn(new WeatherData(18.0, 60.0));

        WeatherAnalyzer analyzer = new WeatherAnalyzer();
        WeatherInsightService service = new WeatherInsightService(apiPort, analyzer);

        WeatherInsight insight = service.getInsightFor("Lisbon");
        assertNotNull(insight);
        assertFalse(insight.isShouldCarryUmbrella());
    }
}

