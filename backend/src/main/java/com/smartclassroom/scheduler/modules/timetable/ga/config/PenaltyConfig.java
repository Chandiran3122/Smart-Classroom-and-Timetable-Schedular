package com.smartclassroom.scheduler.modules.timetable.ga.config;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PenaltyConfig {
    @Builder.Default private int facultySimultaneousPenalty = 10000;
    @Builder.Default private int sectionSimultaneousPenalty = 10000;
    @Builder.Default private int roomOverlapPenalty = 10000;
    @Builder.Default private int labCapacityPenalty = 5000;
    @Builder.Default private int facultyAvailabilityPenalty = 5000;
    @Builder.Default private int roomAvailabilityPenalty = 5000;
    @Builder.Default private int subjectHoursMissingPenalty = 2000;

    @Builder.Default private int facultyShiftPreferencePenalty = 10;
    @Builder.Default private int facultyWorkloadBalancePenalty = 15;
    @Builder.Default private int idleHoursPenalty = 5;
    @Builder.Default private int preferredRoomPenalty = 5;
    @Builder.Default private int preferredLabPenalty = 5;
}
