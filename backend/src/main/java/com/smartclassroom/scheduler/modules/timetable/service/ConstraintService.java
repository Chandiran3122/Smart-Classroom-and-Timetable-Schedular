package com.smartclassroom.scheduler.modules.timetable.service;

import com.smartclassroom.scheduler.modules.timetable.model.constraint.Constraint;
import com.smartclassroom.scheduler.modules.timetable.model.constraint.ConstraintWeight;

import java.util.List;

public interface ConstraintService {

    /** Returns all built-in hard constraints for the scheduling engine. */
    List<Constraint> getHardConstraints();

    /** Returns all built-in soft constraints for the scheduling engine. */
    List<Constraint> getSoftConstraints();

    /** Returns all constraint weights for the fitness function. */
    List<ConstraintWeight> getAllConstraintWeights();
}
