package com.harith.sportsBooking.exception;

public class BadWeatherException extends RuntimeException {
    public BadWeatherException(String message) {
        super(message);
    }
}
