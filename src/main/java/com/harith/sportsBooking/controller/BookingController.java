package com.harith.sportsBooking.controller;


import com.harith.sportsBooking.dto.request.CreateBookingRequest;
import com.harith.sportsBooking.dto.response.BookingResponse;
import com.harith.sportsBooking.entity.Booking;
import com.harith.sportsBooking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponse book(@Valid @RequestBody CreateBookingRequest request) {
        return bookingService.createBooking(request);
    }

    @GetMapping
    public List<BookingResponse> getAllBookings() {
        return bookingService.findAllBookings();
    }

    @GetMapping("{id}")
    public BookingResponse getBookingById(@PathVariable long id) {
        return bookingService.findBookingById(id);
    }

    @DeleteMapping("{id}")
    public BookingResponse cancelBooking(@PathVariable long id) {
        return bookingService.cancelBooking(id);
    }


}
