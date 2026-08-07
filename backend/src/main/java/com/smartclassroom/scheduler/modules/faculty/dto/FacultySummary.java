package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.Designation;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultySummary {

    private String id;
    private String employeeCode;
    private String fullName;
    private Designation designation;
    private String departmentId;
    private String departmentName;
    private String email;
    private EmploymentStatus employmentStatus;
}
