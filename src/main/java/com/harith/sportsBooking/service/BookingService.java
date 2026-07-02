package com.harith.sportsBooking.service;

import com.harith.sportsBooking.dto.request.CreateBookingRequest;
import com.harith.sportsBooking.dto.response.BookingResponse;
import com.harith.sportsBooking.entity.Booking;
import com.harith.sportsBooking.entity.SportsField;
import com.harith.sportsBooking.enums.BookingStatus;
import com.harith.sportsBooking.exception.BadWeatherException;
import com.harith.sportsBooking.exception.BookingConflictException;
import com.harith.sportsBooking.exception.BookingNotFoundException;
import com.harith.sportsBooking.exception.FieldNotFoundException;
import com.harith.sportsBooking.repository.BookingRepository;
import com.harith.sportsBooking.repository.SportsFieldRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final SportsFieldRepository sportsFieldRepository;
    private final WeatherService weatherService;

    public BookingService(BookingRepository bookingRepository,  SportsFieldRepository sportsFieldRepository, WeatherService weatherService) {
        this.bookingRepository = bookingRepository;
        this.sportsFieldRepository = sportsFieldRepository;
        this.weatherService = weatherService;
    }

    private BookingResponse mapToResponse(Booking booking) {
        BookingResponse response = new BookingResponse();

        response.setBookingId(booking.getId());
        response.setFieldId(booking.getSportsField().getId());
        response.setFieldName(booking.getSportsField().getName());
        response.setLocation(booking.getSportsField().getLocation());
        response.setPrice(booking.getSportsField().getPrice());
        response.setClientName(booking.getClientName());
        response.setStartTime(booking.getStartTime());
        response.setEndTime(booking.getEndTime());
        response.setStatus(booking.getStatus());

        return response;
    }

    public BookingResponse createBooking(CreateBookingRequest request) {
        SportsField field = sportsFieldRepository.findById(request.getFieldId()).orElseThrow(() -> new FieldNotFoundException("field doesn't exist"));
        Booking booking = new Booking();
        booking.setClientName(request.getClientName());

        booking.setStartTime(request.getStartTime());

        booking.setEndTime(request.getEndTime());

        booking.setSportsField(field);

        booking.setStatus(BookingStatus.CONFIRMED);

        String location = booking.getSportsField().getLocation();

        if (!booking.getSportsField().isIndoor() && !weatherService.isWeatherSuitable(location)) {
            throw new BadWeatherException("outdoor location is not suitable");
        }
        if (!booking.getStartTime().isBefore(booking.getEndTime())) {
            throw new BadWeatherException(
                    "Outdoor booking is not allowed due to bad weather."
            );
        }

        boolean overlapExists =
                bookingRepository
                        .existsBySportsFieldAndStatusNotAndStartTimeLessThanAndEndTimeGreaterThan(
                                booking.getSportsField(),
                                BookingStatus.CANCELLED,
                                booking.getEndTime(),
                                booking.getStartTime()
                        );

        if (overlapExists) {
            throw new BookingConflictException("Field already booked for selected time");
        }
        Booking savedBooking = bookingRepository.save(booking);


        return mapToResponse(savedBooking);
    }

    public List<BookingResponse> findAllBookings() {
        List<Booking> list = bookingRepository.findAll();
        List<BookingResponse> bookingResponseList = new ArrayList<>();
        for (Booking booking : list) {
            bookingResponseList.add(mapToResponse(booking));
        }
        return bookingResponseList;
    }

    public BookingResponse findBookingById(long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow(() ->
                new BookingNotFoundException("Booking doesn't exist"));

        return mapToResponse(booking);
    }

    public BookingResponse cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow(() ->
                new BookingNotFoundException("Booking doesn't exist"));
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        return mapToResponse(booking);

    }
}