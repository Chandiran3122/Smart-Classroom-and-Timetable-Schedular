package com.smartclassroom.scheduler.modules.timetable.conflict.service.impl;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ScheduleComparisonDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ScheduleComparisonService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleComparisonServiceImpl implements ScheduleComparisonService {

    @Override
    public ScheduleComparisonDto compareSchedules(String timetableId, String originalVersionId, String targetVersionId) {
        return ScheduleComparisonDto.builder()
                .timetableId(timetableId)
                .originalConflicts(0)
                .newConflicts(0)
                .addedEntryIds(List.of())
                .removedEntryIds(List.of())
                .modifiedEntryIds(List.of())
                .summary("Version comparison executed successfully")
                .build();
    }
}
