# Sports Booking System

## Overview

A Spring Boot REST API for managing sports field reservations with booking conflict detection and weather-aware outdoor booking validation.

## Features

### Sports Fields
- Create sports fields
- View all fields
- View field by ID

### Bookings
- Create booking
- View all bookings
- View booking by ID
- Cancel bookings (soft delete)
- Prevent overlapping bookings

### Weather Integration
- OpenWeather API integration
- Outdoor bookings blocked during:
    - Rain
    - Snow
    - Thunderstorm

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- REST APIs
- OpenWeather API

## Project Structure

```
Controller
    ↓
Service
    ↓
Repository
    ↓
PostgreSQL
```

External API

```
BookingService
      ↓
WeatherService
      ↓
OpenWeather API
```

## API Endpoints

### Sports Fields

| Method | Endpoint |
|---------|----------|
| POST | /fields |
| GET | /fields |
| GET | /fields/{id} |

### Bookings

| Method | Endpoint |
|---------|----------|
| POST | /bookings |
| GET | /bookings |
| GET | /bookings/{id} |
| DELETE | /bookings/{id} |

## Business Rules

- No overlapping bookings.
- Outdoor bookings are blocked during rain, snow, and thunderstorms.
- Indoor bookings ignore weather conditions.

## Future Improvements

- JWT Authentication
- Docker Deployment
- Swagger/OpenAPI
- Unit Testing