package com.smartclassroom.scheduler.modules.faculty.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

public class FacultyEvents {

    @Getter
    public static class FacultyDashboardViewedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String facultyId;

        public FacultyDashboardViewedEvent(Object source, String tenantId, String facultyId) {
            super(source);
            this.tenantId = tenantId;
            this.facultyId = facultyId;
        }
    }

    @Getter
    public static class AttendanceMarkedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String facultyId;
        private final String timetableEntryId;
        private final int studentsCount;

        public AttendanceMarkedEvent(Object source, String tenantId, String facultyId, String timetableEntryId, int studentsCount) {
            super(source);
            this.tenantId = tenantId;
            this.facultyId = facultyId;
            this.timetableEntryId = timetableEntryId;
            this.studentsCount = studentsCount;
        }
    }

    @Getter
    public static class AttendanceUpdatedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String facultyId;
        private final String attendanceId;
        private final String oldStatus;
        private final String newStatus;

        public AttendanceUpdatedEvent(Object source, String tenantId, String facultyId, String attendanceId, String oldStatus, String newStatus) {
            super(source);
            this.tenantId = tenantId;
            this.facultyId = facultyId;
            this.attendanceId = attendanceId;
            this.oldStatus = oldStatus;
            this.newStatus = newStatus;
        }
    }

    @Getter
    public static class LeaveAppliedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String facultyId;
        private final String leaveId;

        public LeaveAppliedEvent(Object source, String tenantId, String facultyId, String leaveId) {
            super(source);
            this.tenantId = tenantId;
            this.facultyId = facultyId;
            this.leaveId = leaveId;
        }
    }

    @Getter
    public static class ResourceUploadedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String facultyId;
        private final String resourceId;

        public ResourceUploadedEvent(Object source, String tenantId, String facultyId, String resourceId) {
            super(source);
            this.tenantId = tenantId;
            this.facultyId = facultyId;
            this.resourceId = resourceId;
        }
    }

    @Getter
    public static class ClassCompletedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String facultyId;
        private final String timetableEntryId;

        public ClassCompletedEvent(Object source, String tenantId, String facultyId, String timetableEntryId) {
            super(source);
            this.tenantId = tenantId;
            this.facultyId = facultyId;
            this.timetableEntryId = timetableEntryId;
        }
    }
}
