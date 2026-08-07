package com.smartclassroom.scheduler.modules.attendance.event;

import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceCorrectionEntity;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class AttendanceApprovedEvent extends ApplicationEvent {
    private final AttendanceCorrectionEntity correction;

    public AttendanceApprovedEvent(Object source, AttendanceCorrectionEntity correction) {
        super(source);
        this.correction = correction;
    }
}
