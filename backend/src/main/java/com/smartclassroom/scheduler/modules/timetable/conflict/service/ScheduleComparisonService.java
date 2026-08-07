package com.smartclassroom.scheduler.modules.timetable.conflict.service;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ScheduleComparisonDto;

public interface ScheduleComparisonService {

    ScheduleComparisonDto compareSchedules(String timetableId, String originalVersionId, String targetVersionId);
}
