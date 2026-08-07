package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.TimetableGenerationResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

public interface TimetableGenerationService {

    TimetableGenerationResponse generateAndPublishTimetable(String timetableId, Chromosome bestChromosome, SchedulingContext context, String userId);
}
