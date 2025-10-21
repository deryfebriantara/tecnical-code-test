package com.technical.code.technical.controller;

import com.technical.code.technical.dto.BookingDTO;
import com.technical.code.technical.dto.MeetingRoomDTO;
import com.technical.code.technical.repository.BookingRepository;
import com.technical.code.technical.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")

public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private BookingService bookingService;

    @GetMapping("/room")
    public ResponseEntity<List<MeetingRoomDTO>> getAllRoom(){
        return ResponseEntity.ok(bookingService.getAllMeetingRoom());
    }

    @GetMapping("/booking")
    public ResponseEntity<List<BookingDTO>> getAllBooking(){
        return ResponseEntity.ok(bookingService.getAllBooking());
    }



}
