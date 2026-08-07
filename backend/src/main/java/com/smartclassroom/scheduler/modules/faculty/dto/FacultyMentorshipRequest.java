package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyMentorshipRequest {

    private String batchId;
    private String sectionId;
    private Integer maxMentees;
    private String status;
}
