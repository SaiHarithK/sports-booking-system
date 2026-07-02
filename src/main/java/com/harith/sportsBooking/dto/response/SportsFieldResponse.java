package com.harith.sportsBooking.dto.response;

import com.harith.sportsBooking.enums.FieldCategory;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class SportsFieldResponse {

    private Long id;

    private String name;

    private FieldCategory category;

    private String location;

    private boolean indoor;

    private double price;
}
