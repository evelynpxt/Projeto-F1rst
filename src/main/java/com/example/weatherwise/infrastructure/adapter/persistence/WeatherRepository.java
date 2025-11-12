package com.example.weatherwise.infrastructure.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherRepository<WeatherEntit> extends JpaRepository<WeatherEntit, Long> {
}

