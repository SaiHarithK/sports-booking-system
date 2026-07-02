package com.harith.sportsBooking.repository;

import com.harith.sportsBooking.entity.Booking;
import com.harith.sportsBooking.entity.SportsField;
import com.harith.sportsBooking.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsBySportsFieldAndStatusNotAndStartTimeLessThanAndEndTimeGreaterThan(SportsField sportsField, BookingStatus bookingStatus, LocalDateTime newStartTime, LocalDateTime newEndTime);
}
