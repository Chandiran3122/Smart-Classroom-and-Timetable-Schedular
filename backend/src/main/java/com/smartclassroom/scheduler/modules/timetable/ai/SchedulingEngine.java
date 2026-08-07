package com.smartclassroom.scheduler.modules.timetable.ai;

import com.smartclassroom.scheduler.modules.timetable.dto.TimetableCreateRequest;
import com.smartclassroom.scheduler.modules.timetable.model.constraint.ConstraintViolation;

import java.util.List;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Root interface for the timetable scheduling engine.
 * Will be implemented in Phase 14 using a Genetic Algorithm solver.
 */
public interface SchedulingEngine {

    /**
     * Triggers the scheduling pipeline for the given request.
     * Returns the generated timetable ID on success.
     * Phase 14 will inject the Genetic Algorithm solver implementation.
     */
    String execute(String tenantId, TimetableCreateRequest request);

    /**
     * Returns the list of hard constraint violations found in the last schedule run.
     */
    List<ConstraintViolation> getHardViolations(String timetableId);

    /**
     * Returns the total soft penalty score of the last generated schedule.
     */
    int getSoftPenaltyScore(String timetableId);
}
