package com.example.weatherwise.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;


/**
 * Pacote com entidades JPA para o módulo infrastructure do projeto WeatherWise.
 *
 * Este arquivo é apenas para documentação do pacote.
 */
package com.weatherwise.infrastructure.entity;

@Getter
@Entity
@Table(name = "weather")
public class WeatherEntity {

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

    public WeatherEntity(String city, double temperature, double humidity) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    @Override
    public <WeatherEntit> boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        WeatherEntit that = (WeatherEntit) o;
        if (Double.compare(that.temperature, temperature) == 0
                && Double.compare(that.humidity, humidity) == 0
                && Objects.equals(id, that.id)
                && Objects.equals(city, that.city)) return true;
        else return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, city, temperature, humidity);
    }

    @Override
    public String toString() {
        return "WeatherEntit{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", temperature=" + temperature +
                ", humidity=" + humidity +
                '}';
    }
}
