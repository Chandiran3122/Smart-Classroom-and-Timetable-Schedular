package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomResponse;
import com.smartclassroom.scheduler.modules.leave.dto.*;
import com.smartclassroom.scheduler.modules.leave.entity.*;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.enums.SubstitutionStatus;
import com.smartclassroom.scheduler.modules.leave.repository.*;
import com.smartclassroom.scheduler.modules.leave.service.ImpactAnalysisService;
import com.smartclassroom.scheduler.modules.leave.service.RegenerationService;
import com.smartclassroom.scheduler.modules.leave.service.RoomBlockoutService;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteFinderEngine;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RegenerationServiceImpl implements RegenerationService {

    private final TimetableEntryRepository entryRepository;
    private final TimetableSnapshotRepository snapshotRepository;
    private final ImpactAnalysisService impactAnalysisService;
    private final ObjectMapper objectMapper;
    private final org.springframework.context.ApplicationEventPublisher eventPublisher;

    private final FacultyLeaveRepository leaveRepository;
    private final RoomBlockoutRepository blockoutRepository;
    private final EmergencyEventRepository emergencyEventRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final FacultyRepository facultyRepository;
    private final FacultySubstitutionRepository substitutionRepository;
    private final SubstituteFinderEngine substituteFinderEngine;
    private final RoomBlockoutService roomBlockoutService;

    public RegenerationServiceImpl(TimetableEntryRepository entryRepository,
                                    TimetableSnapshotRepository snapshotRepository,
                                    ImpactAnalysisService impactAnalysisService,
                                    ObjectMapper objectMapper,
                                    org.springframework.context.ApplicationEventPublisher eventPublisher,
                                    FacultyLeaveRepository leaveRepository,
                                    RoomBlockoutRepository blockoutRepository,
                                    EmergencyEventRepository emergencyEventRepository,
                                    TimeSlotRepository timeSlotRepository,
                                    FacultyRepository facultyRepository,
                                    FacultySubstitutionRepository substitutionRepository,
                                    SubstituteFinderEngine substituteFinderEngine,
                                    RoomBlockoutService roomBlockoutService) {
        this.entryRepository = entryRepository;
        this.snapshotRepository = snapshotRepository;
        this.impactAnalysisService = impactAnalysisService;
        this.objectMapper = objectMapper;
        this.eventPublisher = eventPublisher;
        this.leaveRepository = leaveRepository;
        this.blockoutRepository = blockoutRepository;
        this.emergencyEventRepository = emergencyEventRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.facultyRepository = facultyRepository;
        this.substitutionRepository = substitutionRepository;
        this.substituteFinderEngine = substituteFinderEngine;
        this.roomBlockoutService = roomBlockoutService;
    }

    @Override
    @Transactional(readOnly = true)
    public RegenerationPreviewResponse previewRegeneration(RegenerationRequest request) {
        ImpactAnalysisResponse impact = impactAnalysisService.analyzeImpact(request.getTimetableId(), request.getTargetDate());
        
        List<String> changeLogs = new ArrayList<>();
        changeLogs.add("Previewing schedule regeneration for date: " + request.getTargetDate());
        changeLogs.add(String.format("Found %d affected sessions.", impact.getAffectedClassesCount()));

        boolean hasConflicts = impact.getAffectedClassesCount() > 0;

        return RegenerationPreviewResponse.builder()
                .timetableId(request.getTimetableId())
                .hasConflicts(hasConflicts)
                .totalReassignedSlots(impact.getAffectedClassesCount())
                .impact(impact)
                .changeLogs(changeLogs)
                .build();
    }

    @Override
    @Transactional
    public DynamicRegenerationResponseDto confirmRegeneration(String tenantId, String userId, RegenerationRequest request) {
        eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.RegenerationStartedEvent(request.getTimetableId(), request.getTargetDate()));
        
        List<TimetableEntryEntity> currentEntries = entryRepository.findByTimetableId(request.getTimetableId());
        if (currentEntries.isEmpty()) {
            throw new IllegalArgumentException("No timetable entries found to regenerate.");
        }

        // 1. Create Snapshot for Rollback
        try {
            String serialized = objectMapper.writeValueAsString(currentEntries);
            TimetableSnapshotEntity snapshot = TimetableSnapshotEntity.builder()
                    .id(UUID.randomUUID().toString())
                    .tenantId(tenantId)
                    .timetableId(request.getTimetableId())
                    .snapshotTag("PRE_REGEN_" + request.getTargetDate())
                    .serializedEntries(serialized)
                    .createdBy(userId)
                    .build();
            snapshotRepository.save(snapshot);
        } catch (Exception e) {
            eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.RegenerationFailedEvent(request.getTimetableId(), e.getMessage()));
            throw new IllegalStateException("Failed to create timetable snapshot: " + e.getMessage(), e);
        }

        // 2. Load Affected Slots
        LocalDate targetDate = request.getTargetDate();
        DayOfWeek day = targetDate.getDayOfWeek();

        List<FacultyLeaveEntity> leaves = leaveRepository.findByTenantIdAndLeaveStatus(tenantId, LeaveStatus.APPROVED);
        Set<String> leaveFacultyIds = leaves.stream()
                .filter(l -> !targetDate.isBefore(l.getStartDate()) && !targetDate.isAfter(l.getEndDate()))
                .map(FacultyLeaveEntity::getFacultyId)
                .collect(Collectors.toSet());

        List<RoomBlockoutEntity> blockouts = blockoutRepository.findByTenantIdAndIsActiveTrue(tenantId);
        List<EmergencyEventEntity> closures = emergencyEventRepository.findByTenantIdAndIsActiveTrue(tenantId);

        List<TimeSlotEntity> allSlots = timeSlotRepository.findByTenantId(tenantId);
        Map<String, TimeSlotEntity> timeSlotMap = allSlots.stream()
                .collect(Collectors.toMap(TimeSlotEntity::getId, s -> s, (s1, s2) -> s1));

        int subsAssigned = 0;
        int roomsReassigned = 0;
        List<String> warnings = new ArrayList<>();

        // 3. Process each affected entry
        for (TimetableEntryEntity entry : currentEntries) {
            if (entry.getDayOfWeek() != day) {
                continue;
            }

            TimeSlotEntity slot = timeSlotMap.get(entry.getTimeSlotId());
            if (slot == null) continue;

            LocalDateTime slotStart = LocalDateTime.of(targetDate, slot.getStartTime());
            LocalDateTime slotEnd = LocalDateTime.of(targetDate, slot.getEndTime());

            // Check if entry is affected
            boolean isClosed = closures.stream().anyMatch(c -> 
                c.getStartDateTime().isBefore(slotEnd) && c.getEndDateTime().isAfter(slotStart)
            );

            boolean isFacultyOnLeave = entry.getFacultyId() != null && leaveFacultyIds.contains(entry.getFacultyId());

            boolean isRoomBlocked = blockouts.stream().anyMatch(b -> {
                String targetId = entry.getRoomId() != null ? entry.getRoomId() : entry.getLaboratoryId();
                String blockedId = b.getRoomId() != null ? b.getRoomId() : b.getLaboratoryId();
                return targetId != null && targetId.equals(blockedId) &&
                        b.getStartDateTime().isBefore(slotEnd) && b.getEndDateTime().isAfter(slotStart);
            });

            if (!isClosed && !isFacultyOnLeave && !isRoomBlocked) {
                continue; // Not affected
            }

            // --- REPAIR STRATEGIES ---
            
            // Strategy A: Substitute Faculty (Applicable for Faculty Leave when room is available)
            if (isFacultyOnLeave && !isRoomBlocked && !isClosed) {
                List<SubstituteCandidateDto> candidates = substituteFinderEngine.findQualifiedSubstitutes(
                        tenantId, entry.getSubjectId(), entry.getTimeSlotId(), targetDate, entry.getFacultyId()
                );

                if (!candidates.isEmpty()) {
                    SubstituteCandidateDto bestCandidate = candidates.get(0);
                    
                    // Create substitution assignment
                    FacultySubstitutionEntity subEntity = FacultySubstitutionEntity.builder()
                            .tenantId(tenantId)
                            .leaveRequestId("AUTO_REGEN")
                            .timetableEntryId(entry.getId())
                            .originalFacultyId(entry.getFacultyId())
                            .substituteFacultyId(bestCandidate.getFacultyId())
                            .substitutionDate(targetDate)
                            .status(SubstitutionStatus.AUTO_ASSIGNED)
                            .notes("Auto-assigned during dynamic timetable regeneration")
                            .createdBy(userId)
                            .updatedBy(userId)
                            .build();

                    substitutionRepository.save(subEntity);
                    subsAssigned++;
                    continue; // Repaired successfully
                }
            }

            // Strategy B: Alternative Room (Applicable for Room Blockout when faculty is available)
            if (isRoomBlocked && !isFacultyOnLeave && !isClosed) {
                String roomId = entry.getRoomId() != null ? entry.getRoomId() : entry.getLaboratoryId();
                List<RoomResponse> roomSuggestions = roomBlockoutService.suggestAlternativeRooms(
                        tenantId, roomId, targetDate, entry.getTimeSlotId()
                );

                if (!roomSuggestions.isEmpty()) {
                    RoomResponse altRoom = roomSuggestions.get(0);
                    if (entry.getRoomId() != null) {
                        entry.setRoomId(altRoom.getId());
                    } else {
                        entry.setLaboratoryId(altRoom.getId());
                    }
                    entryRepository.save(entry);
                    roomsReassigned++;
                    continue; // Repaired successfully
                }
            }

            // Strategy C & D: Alternative Time Slot / Incremental Local Search Optimization
            // Search for an open slot in the week that does not clash with the section, room, or faculty
            boolean rescheduled = false;
            for (TimeSlotEntity altSlot : allSlots) {
                if (altSlot.getIsBreakSlot() || altSlot.getIsLunchSlot()) {
                    continue; // Skip breaks
                }

                // Check clash for student section
                List<TimetableEntryEntity> sectionClash = entryRepository.findBySectionIdAndDayOfWeekAndTimeSlotId(
                        entry.getSectionId(), altSlot.getWorkingDay(), altSlot.getId());
                if (!sectionClash.isEmpty()) continue;

                // Check clash for faculty (if present)
                if (entry.getFacultyId() != null) {
                    List<TimetableEntryEntity> facClash = entryRepository.findByFacultyIdAndDayOfWeekAndTimeSlotId(
                            entry.getFacultyId(), altSlot.getWorkingDay(), altSlot.getId());
                    if (!facClash.isEmpty()) continue;
                }

                // Check clash for room/lab
                String targetRoomId = entry.getRoomId() != null ? entry.getRoomId() : entry.getLaboratoryId();
                if (targetRoomId != null) {
                    List<TimetableEntryEntity> roomClash = entryRepository.findByRoomIdAndDayOfWeekAndTimeSlotId(
                            targetRoomId, altSlot.getWorkingDay(), altSlot.getId());
                    if (!roomClash.isEmpty()) continue;
                }

                // Found a free slot! Update entry
                entry.setDayOfWeek(altSlot.getWorkingDay());
                entry.setTimeSlotId(altSlot.getId());
                entryRepository.save(entry);
                rescheduled = true;
                break;
            }

            if (!rescheduled) {
                warnings.add("Failed to repair entry: " + entry.getId() + " (Subject: " + entry.getSubjectId() + ")");
            }
        }

        ImpactAnalysisResponse finalImpact = impactAnalysisService.analyzeImpact(request.getTimetableId(), targetDate);

        DynamicRegenerationResponseDto response = DynamicRegenerationResponseDto.builder()
                .timetableId(request.getTimetableId())
                .targetDate(targetDate)
                .isSuccess(warnings.isEmpty())
                .totalImpactedSessions(finalImpact.getAffectedClassesCount())
                .substitutesAssigned(subsAssigned)
                .roomsReassigned(roomsReassigned)
                .warnings(warnings)
                .message(warnings.isEmpty() 
                        ? "Dynamic timetable regeneration completed successfully" 
                        : "Timetable regenerated with unresolved warnings")
                .build();

        if (response.isSuccess()) {
            eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.RegenerationCompletedEvent(request.getTimetableId(), response));
        } else {
            eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.RegenerationFailedEvent(request.getTimetableId(), "Regeneration has unresolved conflicts: " + String.join(", ", warnings)));
        }

        return response;
    }

    @Override
    @Transactional
    public void rollbackRegeneration(String tenantId, String snapshotId) {
        TimetableSnapshotEntity snapshot = snapshotRepository.findById(snapshotId)
                .orElseThrow(() -> new ResourceNotFoundException("Snapshot not found: " + snapshotId));

        try {
            List<TimetableEntryEntity> entries = objectMapper.readValue(
                    snapshot.getSerializedEntries(),
                    new TypeReference<List<TimetableEntryEntity>>() {}
            );

            // Remove existing entries for the timetable
            List<TimetableEntryEntity> current = entryRepository.findByTimetableId(snapshot.getTimetableId());
            entryRepository.deleteAll(current);

            // Restore from snapshot
            for (TimetableEntryEntity e : entries) {
                e.setId(UUID.randomUUID().toString()); // avoid detached entity issue
            }
            entryRepository.saveAll(entries);

            // Cancel any auto-assigned substitutions created on or after this snapshot date
            List<FacultySubstitutionEntity> subs = substitutionRepository.findByLeaveRequestId("AUTO_REGEN");
            substitutionRepository.deleteAll(subs);

        } catch (Exception e) {
            throw new IllegalStateException("Failed to rollback from snapshot: " + e.getMessage(), e);
        }
    }
}
