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
public class StudentPreferenceMatrix {

    private String studentId;
    private List<String> preferredElectiveSubjectIds;
    private int maxRegisteredCredits;
}
