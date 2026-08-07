package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.Designation;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultySearchRequest {

    private String departmentId;
    private Designation designation;
    private EmploymentType employmentType;
    private EmploymentStatus employmentStatus;
    private String searchTerm;
    private int page = 0;
    private int size = 10;
    private String sortBy = "fullName";
    private String sortDirection = "ASC";
}
