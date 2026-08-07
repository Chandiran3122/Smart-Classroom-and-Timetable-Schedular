package com.smartclassroom.scheduler.modules.faculty.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuggestedSubstitute {
    private String facultyId;
    private String facultyName;
    private double affinityScore;
    private String reason; // e.g. "Teaches similar subject, free in this slot"
}
