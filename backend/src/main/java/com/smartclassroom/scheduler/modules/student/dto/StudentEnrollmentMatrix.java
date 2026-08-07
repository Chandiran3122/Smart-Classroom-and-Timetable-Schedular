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
public class StudentEnrollmentMatrix {

    private String programId;
    private String semesterId;
    private int totalEnrolledStudents;
    private List<StudentSummary> enrolledStudents;
}
