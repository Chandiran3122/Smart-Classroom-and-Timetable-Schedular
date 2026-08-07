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
public class StudentTimetableProfile {

    private String studentId;
    private String rollNumber;
    private String programId;
    private String semesterId;
    private String sectionId;
    private String batchId;
    private List<String> registeredSubjectIds;
    private List<String> registeredElectiveSubjectIds;
}
