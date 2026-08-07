package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentConstraintModel {

    private String studentId;
    private String sectionId;
    private StudentTimetableProfile timetableProfile;
    private boolean isEligibleForScheduling;
}
