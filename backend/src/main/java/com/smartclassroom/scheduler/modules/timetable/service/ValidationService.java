package com.smartclassroom.scheduler.modules.timetable.service;

import com.smartclassroom.scheduler.modules.timetable.dto.ValidationResponse;

public interface ValidationService {

    ValidationResponse validateTimetable(String timetableId);
}
