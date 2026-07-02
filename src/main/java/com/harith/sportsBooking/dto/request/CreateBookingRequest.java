package com.harith.sportsBooking.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
public class CreateBookingRequest {

    @NotNull(message = "Field is required")
    private Long fieldId;

    @NotBlank(message = "Client name cannot be empty")
    private String clientName;

    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;

    @NotNull(message = "End time is required")
    private LocalDateTime endTime;
}