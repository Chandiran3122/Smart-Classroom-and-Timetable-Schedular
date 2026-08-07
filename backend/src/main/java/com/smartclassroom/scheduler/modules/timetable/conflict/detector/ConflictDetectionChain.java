package com.smartclassroom.scheduler.modules.timetable.conflict.detector;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictDetailsDto;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ConflictDetectionChain {

    private final List<ConflictDetector> detectors;

    public ConflictDetectionChain(List<ConflictDetector> detectors) {
        this.detectors = detectors;
    }

    public List<ConflictDetailsDto> detectAll(String timetableId, List<TimetableEntryEntity> entries) {
        List<ConflictDetailsDto> allConflicts = new ArrayList<>();
        for (ConflictDetector detector : detectors) {
            allConflicts.addAll(detector.detect(timetableId, entries));
        }
        return allConflicts;
    }
}
