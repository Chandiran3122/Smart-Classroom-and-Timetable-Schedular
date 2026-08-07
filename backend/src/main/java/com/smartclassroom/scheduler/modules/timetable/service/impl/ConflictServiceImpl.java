package com.smartclassroom.scheduler.modules.timetable.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.timetable.dto.ConflictResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.ConflictType;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableConflictEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.mapper.ConflictMapper;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableConflictRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableRepository;
import com.smartclassroom.scheduler.modules.timetable.service.ConflictService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ConflictServiceImpl implements ConflictService {

    private final TimetableConflictRepository conflictRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimetableRepository timetableRepository;
    private final ConflictMapper conflictMapper;

    public ConflictServiceImpl(TimetableConflictRepository conflictRepository,
                               TimetableEntryRepository entryRepository,
                               TimetableRepository timetableRepository,
                               ConflictMapper conflictMapper) {
        this.conflictRepository = conflictRepository;
        this.entryRepository = entryRepository;
        this.timetableRepository = timetableRepository;
        this.conflictMapper = conflictMapper;
    }

    @Override
    @Transactional
    public List<ConflictResponse> detectConflicts(String timetableId) {
        if (!timetableRepository.existsById(timetableId))
            throw new ResourceNotFoundException("Timetable not found: " + timetableId);

        conflictRepository.deleteByTimetableId(timetableId);

        List<TimetableEntryEntity> entries = entryRepository.findByTimetableId(timetableId);
        String tenantId = entries.isEmpty() ? "unknown" : entries.get(0).getTenantId();
        List<TimetableConflictEntity> detected = new ArrayList<>();

        // Faculty conflict detection
        Map<String, List<TimetableEntryEntity>> facultyDaySlot = entries.stream()
                .collect(Collectors.groupingBy(e -> e.getFacultyId() + "|" + e.getDayOfWeek() + "|" + e.getTimeSlotId()));
        for (Map.Entry<String, List<TimetableEntryEntity>> entry : facultyDaySlot.entrySet()) {
            if (entry.getValue().size() > 1) {
                TimetableEntryEntity e0 = entry.getValue().get(0);
                detected.add(TimetableConflictEntity.builder()
                        .tenantId(tenantId)
                        .timetableId(timetableId)
                        .conflictType(ConflictType.FACULTY_CONFLICT)
                        .severity(ConstraintSeverity.HARD)
                        .description("Faculty " + e0.getFacultyId() + " double-booked on " + e0.getDayOfWeek() + " slot " + e0.getTimeSlotId())
                        .penaltyScore(Integer.MAX_VALUE)
                        .entityIdsJson("[\"" + e0.getFacultyId() + "\"]")
                        .build());
            }
        }

        // Room conflict detection
        Map<String, List<TimetableEntryEntity>> roomDaySlot = entries.stream()
                .collect(Collectors.groupingBy(e -> e.getRoomId() + "|" + e.getDayOfWeek() + "|" + e.getTimeSlotId()));
        for (Map.Entry<String, List<TimetableEntryEntity>> entry : roomDaySlot.entrySet()) {
            if (entry.getValue().size() > 1) {
                TimetableEntryEntity e0 = entry.getValue().get(0);
                detected.add(TimetableConflictEntity.builder()
                        .tenantId(tenantId)
                        .timetableId(timetableId)
                        .conflictType(ConflictType.ROOM_CONFLICT)
                        .severity(ConstraintSeverity.HARD)
                        .description("Room " + e0.getRoomId() + " double-booked on " + e0.getDayOfWeek() + " slot " + e0.getTimeSlotId())
                        .penaltyScore(Integer.MAX_VALUE)
                        .entityIdsJson("[\"" + e0.getRoomId() + "\"]")
                        .build());
            }
        }

        // Section conflict detection
        Map<String, List<TimetableEntryEntity>> sectionDaySlot = entries.stream()
                .collect(Collectors.groupingBy(e -> e.getSectionId() + "|" + e.getDayOfWeek() + "|" + e.getTimeSlotId()));
        for (Map.Entry<String, List<TimetableEntryEntity>> entry : sectionDaySlot.entrySet()) {
            if (entry.getValue().size() > 1) {
                TimetableEntryEntity e0 = entry.getValue().get(0);
                detected.add(TimetableConflictEntity.builder()
                        .tenantId(tenantId)
                        .timetableId(timetableId)
                        .conflictType(ConflictType.SECTION_CONFLICT)
                        .severity(ConstraintSeverity.HARD)
                        .description("Section " + e0.getSectionId() + " has two classes on " + e0.getDayOfWeek() + " slot " + e0.getTimeSlotId())
                        .penaltyScore(Integer.MAX_VALUE)
                        .entityIdsJson("[\"" + e0.getSectionId() + "\"]")
                        .build());
            }
        }

        if (!detected.isEmpty()) conflictRepository.saveAll(detected);
        return conflictMapper.toDtoList(detected);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConflictResponse> getConflictsByTimetable(String timetableId) {
        return conflictMapper.toDtoList(conflictRepository.findByTimetableId(timetableId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConflictResponse> getHardConflicts(String timetableId) {
        return conflictMapper.toDtoList(conflictRepository.findByTimetableIdAndSeverity(timetableId, ConstraintSeverity.HARD));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConflictResponse> getSoftConflicts(String timetableId) {
        return conflictMapper.toDtoList(conflictRepository.findByTimetableIdAndSeverity(timetableId, ConstraintSeverity.SOFT));
    }

    @Override
    @Transactional(readOnly = true)
    public int getHardConflictCount(String timetableId) {
        return conflictRepository.countByTimetableIdAndSeverity(timetableId, ConstraintSeverity.HARD);
    }

    @Override
    @Transactional
    public void clearConflicts(String timetableId) {
        conflictRepository.deleteByTimetableId(timetableId);
    }
}
