package com.harith.sportsBooking.dto.weather;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class WeatherResponse {

    private String name;
    private List<Weather> weather;
    private Main main;
}
