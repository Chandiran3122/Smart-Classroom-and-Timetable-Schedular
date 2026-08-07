package com.smartclassroom.scheduler.modules.timetable.service;

import com.smartclassroom.scheduler.modules.timetable.dto.ConflictResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;

import java.util.List;

public interface ConflictService {

    List<ConflictResponse> detectConflicts(String timetableId);

    List<ConflictResponse> getConflictsByTimetable(String timetableId);

    List<ConflictResponse> getHardConflicts(String timetableId);

    List<ConflictResponse> getSoftConflicts(String timetableId);

    int getHardConflictCount(String timetableId);

    void clearConflicts(String timetableId);
}
