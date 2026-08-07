package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.AvailabilityType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyAvailabilityMatrix {

    private String facultyId;
    private String employeeCode;
    private List<TimeSlotAvailability> availabilityGrid;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TimeSlotAvailability {
        private DayOfWeek dayOfWeek;
        private LocalTime startTime;
        private LocalTime endTime;
        private AvailabilityType availabilityType;
        private boolean isAvailableForScheduling;
    }
}
