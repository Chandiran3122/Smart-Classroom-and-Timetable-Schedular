package com.smartclassroom.scheduler.modules.faculty.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeachingRecommendation {
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private String recommendedPedagogy; // e.g. "Interactive Problem Solving", "Visual Lab Demonstrations"
    private List<String> focusAreas;
    private String confidenceScore;
}
