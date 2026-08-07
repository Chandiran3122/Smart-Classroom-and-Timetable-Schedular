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
public class ElectiveSchedulingModel {

    private String electiveGroupId;
    private String subjectId;
    private int enrolledStudentCount;
    private List<String> enrolledStudentIds;
    private boolean requiresSpecializedLab;
}
