package com.technical.code.technical.dto;

import com.technical.code.technical.model.Booking;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDTO {
    private Long id;
    private String name;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer numberOfPeople;
    private String roomName;
    private Integer roomCapacity;

    public static BookingDTO fromEntity(Booking booking) {
        return new BookingDTO(
                booking.getId(),
                booking.getName(),
                LocalDateTime.parse(booking.getStartTime().toString()),
                LocalDateTime.parse(booking.getEndTime().toString()),
                booking.getNumberOfPeople(),
                booking.getMeetingRoom().getName(),
                booking.getMeetingRoom().getCapacity()
        );
    }
}
