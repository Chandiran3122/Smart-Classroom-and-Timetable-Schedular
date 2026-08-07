package com.smartclassroom.scheduler.modules.leave.dto;

import com.smartclassroom.scheduler.modules.leave.enums.BlockoutReason;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomBlockoutRequestDto {

    private String roomId;
    private String laboratoryId;
    private BlockoutReason blockoutReason;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String description;
}
