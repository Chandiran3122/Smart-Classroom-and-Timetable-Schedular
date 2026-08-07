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
public class StudentSectionMatrix {

    private String sectionId;
    private String sectionName;
    private int capacity;
    private int currentStrength;
    private List<String> studentIds;
}
