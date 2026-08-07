package com.smartclassroom.scheduler.modules.attendance.event;

import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class AttendanceMarkedEvent extends ApplicationEvent {
    private final AttendanceEntity attendance;

    public AttendanceMarkedEvent(Object source, AttendanceEntity attendance) {
        super(source);
        this.attendance = attendance;
    }
}
