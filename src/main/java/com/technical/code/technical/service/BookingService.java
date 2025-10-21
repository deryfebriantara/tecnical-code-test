package com.technical.code.technical.service;

import com.technical.code.technical.dto.BookingDTO;
import com.technical.code.technical.dto.MeetingRoomDTO;
import com.technical.code.technical.repository.BookingRepository;
import com.technical.code.technical.repository.MeetingRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private MeetingRoomRepository meetingRoomRepository;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

    public List<MeetingRoomDTO>  getAllMeetingRoom(){
        return meetingRoomRepository.findAll()
                .stream()
                .map(MeetingRoomDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<BookingDTO>  getAllBooking(){
        return bookingRepository.findAll()
                .stream()
                .map(BookingDTO::fromEntity)
                .collect(Collectors.toList());
    }




}
