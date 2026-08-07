package com.smartclassroom.scheduler.modules.timetable.service.impl;

import com.smartclassroom.scheduler.modules.timetable.dto.ValidationResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableConflictEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableConflictRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.service.ValidationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ValidationServiceImpl implements ValidationService {

    private final TimetableConflictRepository conflictRepository;
    private final TimetableEntryRepository entryRepository;

    public ValidationServiceImpl(TimetableConflictRepository conflictRepository,
                                 TimetableEntryRepository entryRepository) {
        this.conflictRepository = conflictRepository;
        this.entryRepository = entryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ValidationResponse validateTimetable(String timetableId) {
        List<TimetableConflictEntity> hardConflicts = conflictRepository
                .findByTimetableIdAndSeverity(timetableId, ConstraintSeverity.HARD);
        List<TimetableConflictEntity> softConflicts = conflictRepository
                .findByTimetableIdAndSeverity(timetableId, ConstraintSeverity.SOFT);

        int softPenalty = softConflicts.stream().mapToInt(TimetableConflictEntity::getPenaltyScore).sum();
        boolean isValid = hardConflicts.isEmpty();

        List<String> hardMessages = hardConflicts.stream()
                .map(TimetableConflictEntity::getDescription).collect(Collectors.toList());
        List<String> softMessages = softConflicts.stream()
                .map(TimetableConflictEntity::getDescription).collect(Collectors.toList());

        int entryCount = entryRepository.findByTimetableId(timetableId).size();

        String summary = isValid
                ? String.format("Timetable is VALID. %d entries, 0 hard violations, %d soft penalty points.", entryCount, softPenalty)
                : String.format("Timetable has %d HARD violations that must be resolved before publishing.", hardConflicts.size());

        return ValidationResponse.builder()
                .timetableId(timetableId)
                .isValid(isValid)
                .hardViolationCount(hardConflicts.size())
                .softPenaltyScore(softPenalty)
                .hardViolationMessages(hardMessages)
                .softViolationMessages(softMessages)
                .summary(summary)
                .build();
    }
}
