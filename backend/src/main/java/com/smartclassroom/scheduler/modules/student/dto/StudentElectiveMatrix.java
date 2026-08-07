package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentElectiveMatrix {

    private String electiveGroupId;
    private String electiveGroupName;
    private Map<String, Integer> subjectDemandCounts;
    private List<StudentElectiveMapping> studentChoices;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StudentElectiveMapping {
        private String studentId;
        private String selectedSubjectId;
        private int priority;
    }
}
