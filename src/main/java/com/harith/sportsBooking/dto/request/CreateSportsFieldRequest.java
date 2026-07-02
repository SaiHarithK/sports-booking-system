package com.harith.sportsBooking.dto.request;

import com.harith.sportsBooking.enums.FieldCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateSportsFieldRequest {

    @NotBlank(message = "Field name is required")
    private String name;

    @NotNull(message = "Category is required")
    private FieldCategory category;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Please specify whether the field is indoor")
    private Boolean indoor;

    @Positive(message = "Price must be greater than 0")
    private double price;
}