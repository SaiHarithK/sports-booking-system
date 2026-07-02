package com.harith.sportsBooking.entity;

import com.harith.sportsBooking.enums.BookingStatus;
import com.harith.sportsBooking.enums.FieldCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Normalized;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @NotBlank(message = "Client name cannot be empty")
    private String clientName;

    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;

    @NotNull(message = "End time is required")
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    @NotNull
    @NotNull(message = "Status is required")
    private BookingStatus status;

    @ManyToOne
    @NotNull(message = "Sportsfield is required")
    private SportsField sportsField;
}
