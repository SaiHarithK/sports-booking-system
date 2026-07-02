package com.harith.sportsBooking.repository;

import com.harith.sportsBooking.entity.SportsField;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SportsFieldRepository
        extends JpaRepository<SportsField, Long> {

}