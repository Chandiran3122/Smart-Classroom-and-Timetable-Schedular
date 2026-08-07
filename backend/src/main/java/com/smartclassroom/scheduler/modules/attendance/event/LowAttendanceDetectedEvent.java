package com.smartclassroom.scheduler.modules.attendance.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class LowAttendanceDetectedEvent extends ApplicationEvent {
    private final String studentId;
    private final double attendancePercentage;

    public LowAttendanceDetectedEvent(Object source, String studentId, double attendancePercentage) {
        super(source);
        this.studentId = studentId;
        this.attendancePercentage = attendancePercentage;
    }
}
