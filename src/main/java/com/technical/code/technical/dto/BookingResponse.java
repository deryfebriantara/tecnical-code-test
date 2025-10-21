package com.technical.code.technical.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private boolean success;
    private String message;
    private BookingDTO booking;
    private String suggestion;

    public BookingResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public BookingResponse(boolean success,String message, String suggestion) {
        this.success = success;
        this.suggestion = suggestion;
        this.message = message;
    }
}
