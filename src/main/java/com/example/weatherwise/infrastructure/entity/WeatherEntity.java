package com.example.weatherwise.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

/**
 * Entidade JPA que representa uma medição climática armazenada no banco de dados.
 */
@Getter
@Entity
@Table(name = "weather")
public class WeatherEntity {

    // Getters e Setters (boa prática para JPA)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String city;

    @Setter
    private double temperature;
    @Setter
    private double humidity;

    // Constructor padrão exigido pelo JPA
    protected WeatherEntity() {}

    public WeatherEntity(String city, double temperature, double humidity) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WeatherEntity that)) return false;
        return Double.compare(that.temperature, temperature


