package com.technical.code.technical.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {

    private String name;
    private LocalDate time;
    private Integer durationMinutes;
    private Integer numberOfPeople;
}
