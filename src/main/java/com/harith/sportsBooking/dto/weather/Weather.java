package com.harith.sportsBooking.dto.weather;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Weather {
    private String description;
    private String main;
}
