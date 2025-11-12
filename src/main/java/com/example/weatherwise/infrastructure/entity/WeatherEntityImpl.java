package com.example.weatherwise.infrastructure.entity;

/**
 * Implementação concreta de {@link WeatherEntity}.
 * Pode ser utilizada para instanciar objetos de forma explícita,
 * útil em casos de herança ou padrões como Factory.
 */
public class WeatherEntityImpl extends WeatherEntity {

    public WeatherEntityImpl() {
        super();
    }

    public WeatherEntityImpl(String city, double temperature, double humidity) {
        super(city, temperature, humidity);
    }
}

