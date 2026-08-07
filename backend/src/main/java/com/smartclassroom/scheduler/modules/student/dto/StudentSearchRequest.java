package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentSearchRequest {

    private String departmentId;
    private String programId;
    private String semesterId;
    private String sectionId;
    private String batchId;
    private String mentorFacultyId;
    private StudentStatus currentStatus;
    private String searchTerm;
    private int page = 0;
    private int size = 10;
    private String sortBy = "rollNumber";
    private String sortDirection = "ASC";
}
