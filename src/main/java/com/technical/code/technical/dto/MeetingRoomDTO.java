package com.technical.code.technical.dto;

import com.technical.code.technical.model.MeetingRoom;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MeetingRoomDTO {

    private Long id;
    private String name;
    private Integer capacity;

    public static MeetingRoomDTO fromEntity(MeetingRoom meetingRoom) {
        return new MeetingRoomDTO(
                meetingRoom.getId(),
                meetingRoom.getName(),
                meetingRoom.getCapacity()
        );
    }
}
