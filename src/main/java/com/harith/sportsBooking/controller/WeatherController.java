package com.harith.sportsBooking.controller;

import com.harith.sportsBooking.dto.weather.WeatherResponse;
import com.harith.sportsBooking.service.WeatherService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public WeatherResponse weather() {
        return weatherService.getWeather("Bangalore");
    }
}
