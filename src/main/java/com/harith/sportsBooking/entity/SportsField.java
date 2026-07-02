package com.harith.sportsBooking.entity;

import com.harith.sportsBooking.enums.FieldCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.annotation.processing.Generated;
@Getter
@Setter
@NoArgsConstructor
@Entity
public class SportsField {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "field cant be empty")
    private String name;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "field cant be empty")
    private FieldCategory category;

    @NotBlank(message = "field cant be empty")
    private String location;

    private boolean indoor;

    @Positive(message = "field value should be > 0")
    private double price;
}
