package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.TeachingPriority;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeachingEligibilityModel {

    private String facultyId;
    private String employeeCode;
    private String facultyName;
    private List<SubjectEligibilityItem> eligibleSubjects;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SubjectEligibilityItem {
        private String subjectId;
        private String subjectCode;
        private String subjectName;
        private TeachingPriority priority;
        private boolean minQualificationMet;
        private int maxWeeklyTeachingHours;
    }
}
