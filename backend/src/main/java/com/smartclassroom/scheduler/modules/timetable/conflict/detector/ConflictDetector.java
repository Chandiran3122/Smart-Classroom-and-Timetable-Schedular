package com.smartclassroom.scheduler.modules.timetable.conflict.detector;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictDetailsDto;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;

import java.util.List;

public interface ConflictDetector {

    List<ConflictDetailsDto> detect(String timetableId, List<TimetableEntryEntity> entries);
}
