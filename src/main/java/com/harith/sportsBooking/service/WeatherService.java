package com.harith.sportsBooking.service;

import com.harith.sportsBooking.dto.weather.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Set;

@Service
public class WeatherService {

    private final RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.base.url}")
    private String baseUrl;

    private static final Set<String> BAD_WEATHER =
            Set.of("Rain", "Snow", "Thunderstorm");

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public WeatherResponse getWeather(String location) {

        String url = baseUrl +
                "?q=" + location +
                "&appid=" + apiKey +
                "&units=metric";

        return restTemplate.getForObject(url, WeatherResponse.class);
    }

    public boolean isWeatherSuitable(String location) {

        WeatherResponse weatherResponse = getWeather(location);

        String condition = weatherResponse
                .getWeather()
                .get(0)
                .getMain();

        return !BAD_WEATHER.contains(condition);
    }
}