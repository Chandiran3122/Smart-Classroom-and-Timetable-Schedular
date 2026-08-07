package com.smartclassroom.scheduler.modules.timetable.conflict.service;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictRequest;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictResponseDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictSummaryResponse;

public interface ConflictDetectionService {

    ConflictResponseDto detectConflicts(ConflictRequest request);

    ConflictSummaryResponse getConflictSummary(String timetableId);
}
