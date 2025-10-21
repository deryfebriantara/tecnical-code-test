package com.technical.code.technical.repository;

import com.technical.code.technical.model.Booking;
import com.technical.code.technical.model.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking>  findByMeetingRoomId(Long id);

    @Query("SELECT b FROM Booking b where b.meetingRoom = :meetingRoom " +
            "AND ((b.startTime < :endTime AND b.endTime > :startTime))" )
    List<Booking> findConflictingBookings(
            @Param("meetingRoom") MeetingRoom room,
            @Param("startTime")LocalTime startTIme,
            @Param("endTime")LocalTime endTime
            );
}
