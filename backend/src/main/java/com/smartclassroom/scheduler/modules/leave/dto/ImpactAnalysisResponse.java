package com.smartclassroom.scheduler.modules.leave.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImpactAnalysisResponse {

    private int affectedClassesCount;
    private int affectedFacultyCount;
    private int affectedStudentsCount;
    private int affectedRoomsCount;
    private List<String> affectedClassNames;
    private List<String> affectedFacultyNames;
    private List<String> affectedRoomNames;
}
