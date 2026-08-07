package com.smartclassroom.scheduler.modules.timetable.service.impl;

import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintPriority;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintType;
import com.smartclassroom.scheduler.modules.timetable.model.constraint.*;
import com.smartclassroom.scheduler.modules.timetable.service.ConstraintService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConstraintServiceImpl implements ConstraintService {

    @Override
    public List<Constraint> getHardConstraints() {
        return List.of(
            HardConstraint.builder()
                .constraintId("HC-001")
                .constraintName("Faculty Simultaneous Teaching Prevention")
                .constraintType(ConstraintType.FACULTY_SIMULTANEOUS)
                .priority(ConstraintPriority.CRITICAL)
                .build(),
            HardConstraint.builder()
                .constraintId("HC-002")
                .constraintName("Student Section Simultaneous Class Prevention")
                .constraintType(ConstraintType.STUDENT_SECTION_SIMULTANEOUS)
                .priority(ConstraintPriority.CRITICAL)
                .build(),
            HardConstraint.builder()
                .constraintId("HC-003")
                .constraintName("Room Double-Booking Prevention")
                .constraintType(ConstraintType.ROOM_OVERLAP)
                .priority(ConstraintPriority.CRITICAL)
                .build(),
            HardConstraint.builder()
                .constraintId("HC-004")
                .constraintName("Laboratory Capacity Validation")
                .constraintType(ConstraintType.LABORATORY_CAPACITY)
                .priority(ConstraintPriority.HIGH)
                .build(),
            HardConstraint.builder()
                .constraintId("HC-005")
                .constraintName("Faculty Availability Validation")
                .constraintType(ConstraintType.FACULTY_AVAILABILITY)
                .priority(ConstraintPriority.HIGH)
                .build(),
            HardConstraint.builder()
                .constraintId("HC-006")
                .constraintName("Room Availability Validation")
                .constraintType(ConstraintType.ROOM_AVAILABILITY)
                .priority(ConstraintPriority.HIGH)
                .build(),
            HardConstraint.builder()
                .constraintId("HC-007")
                .constraintName("Subject Hours Per Week Compliance")
                .constraintType(ConstraintType.SUBJECT_HOURS_PER_WEEK)
                .priority(ConstraintPriority.HIGH)
                .build(),
            HardConstraint.builder()
                .constraintId("HC-008")
                .constraintName("Working Day Validation")
                .constraintType(ConstraintType.WORKING_DAY_VALIDATION)
                .priority(ConstraintPriority.CRITICAL)
                .build()
        );
    }

    @Override
    public List<Constraint> getSoftConstraints() {
        return List.of(
            SoftConstraint.builder()
                .constraintId("SC-001")
                .constraintName("Faculty Morning Shift Preference")
                .constraintType(ConstraintType.SHIFT_PREFERENCE)
                .priority(ConstraintPriority.MEDIUM)
                .penaltyScore(10)
                .build(),
            SoftConstraint.builder()
                .constraintId("SC-002")
                .constraintName("Balanced Faculty Workload Distribution")
                .constraintType(ConstraintType.BALANCED_WORKLOAD)
                .priority(ConstraintPriority.MEDIUM)
                .penaltyScore(15)
                .build(),
            SoftConstraint.builder()
                .constraintId("SC-003")
                .constraintName("Minimum Faculty Idle Hours")
                .constraintType(ConstraintType.MINIMUM_IDLE_HOURS)
                .priority(ConstraintPriority.LOW)
                .penaltyScore(5)
                .build(),
            SoftConstraint.builder()
                .constraintId("SC-004")
                .constraintName("Faculty Preferred Room Assignment")
                .constraintType(ConstraintType.PREFERRED_ROOM)
                .priority(ConstraintPriority.LOW)
                .penaltyScore(5)
                .build(),
            SoftConstraint.builder()
                .constraintId("SC-005")
                .constraintName("Faculty Preferred Laboratory Assignment")
                .constraintType(ConstraintType.PREFERRED_LABORATORY)
                .priority(ConstraintPriority.LOW)
                .penaltyScore(5)
                .build(),
            SoftConstraint.builder()
                .constraintId("SC-006")
                .constraintName("Faculty Preferred Lecture Sequence")
                .constraintType(ConstraintType.PREFERRED_SEQUENCE)
                .priority(ConstraintPriority.LOW)
                .penaltyScore(8)
                .build()
        );
    }

    @Override
    public List<ConstraintWeight> getAllConstraintWeights() {
        return List.of(
            ConstraintWeight.builder().constraintType(ConstraintType.FACULTY_SIMULTANEOUS).severity(ConstraintSeverity.HARD).priority(ConstraintPriority.CRITICAL).weight(1.0).basePenalty(Integer.MAX_VALUE).build(),
            ConstraintWeight.builder().constraintType(ConstraintType.ROOM_OVERLAP).severity(ConstraintSeverity.HARD).priority(ConstraintPriority.CRITICAL).weight(1.0).basePenalty(Integer.MAX_VALUE).build(),
            ConstraintWeight.builder().constraintType(ConstraintType.SHIFT_PREFERENCE).severity(ConstraintSeverity.SOFT).priority(ConstraintPriority.MEDIUM).weight(1.0).basePenalty(10).build(),
            ConstraintWeight.builder().constraintType(ConstraintType.BALANCED_WORKLOAD).severity(ConstraintSeverity.SOFT).priority(ConstraintPriority.MEDIUM).weight(1.5).basePenalty(15).build(),
            ConstraintWeight.builder().constraintType(ConstraintType.MINIMUM_IDLE_HOURS).severity(ConstraintSeverity.SOFT).priority(ConstraintPriority.LOW).weight(0.8).basePenalty(5).build()
        );
    }
}
