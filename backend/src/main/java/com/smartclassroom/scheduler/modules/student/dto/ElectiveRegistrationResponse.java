package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.ElectiveRegistrationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ElectiveRegistrationResponse {

    private String id;
    private String tenantId;
    private String studentId;
    private String studentName;
    private String curriculumId;
    private String electiveGroupId;
    private String electiveGroupName;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private Integer preferencePriority;
    private ElectiveRegistrationStatus registrationStatus;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
