package com.smartclassroom.scheduler.modules.student.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskAlert {
    private String alertType; // ATTENDANCE_RISK, PERFORMANCE_RISK, ENGAGEMENT_RISK
    private String severity; // INFO, WARNING, CRITICAL
    private String message;
}
