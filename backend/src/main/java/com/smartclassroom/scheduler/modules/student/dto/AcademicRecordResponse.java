package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcademicRecordResponse {
    private String studentId;
    private String departmentId;
    private String departmentName;
    private String programId;
    private String programName;
    private String currentSemesterId;
    private String currentSemesterName;
    private String sectionId;
    private String sectionCode;
    private double cgpa;
    private int earnedCredits;
    private List<SubjectDetailDto> enrolledSubjects;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SubjectDetailDto {
        private String subjectId;
        private String subjectCode;
        private String subjectName;
        private int credits;
        private String instructorName;
    }
}
