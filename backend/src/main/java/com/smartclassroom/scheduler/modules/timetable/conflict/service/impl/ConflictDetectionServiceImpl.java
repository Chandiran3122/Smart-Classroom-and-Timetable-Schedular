package com.smartclassroom.scheduler.modules.timetable.conflict.service.impl;

import com.smartclassroom.scheduler.modules.timetable.conflict.detector.ConflictDetectionChain;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.*;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.ConflictSeverityLevel;
import com.smartclassroom.scheduler.modules.timetable.conflict.event.ConflictDetectedEvent;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ConflictDetectionService;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ConflictDetectionServiceImpl implements ConflictDetectionService {

    private final TimetableEntryRepository entryRepository;
    private final ConflictDetectionChain detectionChain;
    private final ApplicationEventPublisher eventPublisher;

    public ConflictDetectionServiceImpl(TimetableEntryRepository entryRepository,
                                         ConflictDetectionChain detectionChain,
                                         ApplicationEventPublisher eventPublisher) {
        this.entryRepository = entryRepository;
        this.detectionChain = detectionChain;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public ConflictResponseDto detectConflicts(ConflictRequest request) {
        List<TimetableEntryEntity> entries = entryRepository.findByTimetableId(request.getTimetableId());
        List<ConflictDetailsDto> conflicts = detectionChain.detectAll(request.getTimetableId(), entries);

        int critical = 0, high = 0, medium = 0, low = 0;
        for (ConflictDetailsDto c : conflicts) {
            if (c.getSeverity() == ConflictSeverityLevel.CRITICAL) critical++;
            else if (c.getSeverity() == ConflictSeverityLevel.HIGH) high++;
            else if (c.getSeverity() == ConflictSeverityLevel.MEDIUM) medium++;
            else if (c.getSeverity() == ConflictSeverityLevel.LOW) low++;
        }

        ConflictResponseDto response = ConflictResponseDto.builder()
                .timetableId(request.getTimetableId())
                .isClean(conflicts.isEmpty())
                .totalConflictsCount(conflicts.size())
                .criticalCount(critical)
                .highCount(high)
                .mediumCount(medium)
                .lowCount(low)
                .conflicts(conflicts)
                .build();

        eventPublisher.publishEvent(new ConflictDetectedEvent(request.getTimetableId(), response));
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public ConflictSummaryResponse getConflictSummary(String timetableId) {
        ConflictResponseDto fullResponse = detectConflicts(ConflictRequest.builder().timetableId(timetableId).build());

        Map<String, Integer> categoryBreakdown = new HashMap<>();
        Map<String, Integer> severityBreakdown = new HashMap<>();

        for (ConflictDetailsDto c : fullResponse.getConflicts()) {
            categoryBreakdown.put(c.getCategory().name(), categoryBreakdown.getOrDefault(c.getCategory().name(), 0) + 1);
            severityBreakdown.put(c.getSeverity().name(), severityBreakdown.getOrDefault(c.getSeverity().name(), 0) + 1);
        }

        double healthScore = fullResponse.isClean() ? 100.0 : Math.max(0.0, 100.0 - (fullResponse.getCriticalCount() * 25.0 + fullResponse.getHighCount() * 10.0));

        return ConflictSummaryResponse.builder()
                .timetableId(timetableId)
                .totalConflicts(fullResponse.getTotalConflictsCount())
                .categoryBreakdown(categoryBreakdown)
                .severityBreakdown(severityBreakdown)
                .healthScore(healthScore)
                .build();
    }
}
