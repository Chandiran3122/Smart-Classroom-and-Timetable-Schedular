package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentSummary {

    private String id;
    private String universityRegistrationNumber;
    private String rollNumber;
    private String fullName;
    private String programId;
    private String programName;
    private String semesterId;
    private String semesterName;
    private String sectionId;
    private String sectionName;
    private StudentStatus currentStatus;
}
