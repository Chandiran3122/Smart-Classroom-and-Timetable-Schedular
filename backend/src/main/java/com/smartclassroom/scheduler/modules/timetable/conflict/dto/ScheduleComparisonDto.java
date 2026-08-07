package com.smartclassroom.scheduler.modules.timetable.conflict.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduleComparisonDto {

    private String timetableId;
    private int originalConflicts;
    private int newConflicts;
    private List<String> addedEntryIds;
    private List<String> removedEntryIds;
    private List<String> modifiedEntryIds;
    private String summary;
}
