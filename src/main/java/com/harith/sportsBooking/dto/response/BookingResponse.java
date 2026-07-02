package com.harith.sportsBooking.dto.response;

import com.harith.sportsBooking.entity.Booking;
import com.harith.sportsBooking.enums.BookingStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
public class BookingResponse {
    private Long bookingId;

    private Long fieldId;
    private String fieldName;
    private String location;
    private double price;

    private String clientName;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private BookingStatus status;


}
