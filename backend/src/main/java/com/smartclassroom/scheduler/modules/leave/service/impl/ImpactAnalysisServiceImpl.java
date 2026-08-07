package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.leave.dto.ImpactAnalysisResponse;
import com.smartclassroom.scheduler.modules.leave.entity.EmergencyEventEntity;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.entity.RoomBlockoutEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.repository.EmergencyEventRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.leave.repository.RoomBlockoutRepository;
import com.smartclassroom.scheduler.modules.leave.service.ImpactAnalysisService;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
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
public class ImpactAnalysisServiceImpl implements ImpactAnalysisService {

    private final TimetableEntryRepository entryRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final FacultyLeaveRepository leaveRepository;
    private final RoomBlockoutRepository blockoutRepository;
    private final EmergencyEventRepository emergencyEventRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final FacultyRepository facultyRepository;
    private final RoomRepository roomRepository;

    public ImpactAnalysisServiceImpl(TimetableEntryRepository entryRepository,
                                     TimeSlotRepository timeSlotRepository,
                                     FacultyLeaveRepository leaveRepository,
                                     RoomBlockoutRepository blockoutRepository,
                                     EmergencyEventRepository emergencyEventRepository,
                                     StudentRepository studentRepository,
                                     SubjectRepository subjectRepository,
                                     FacultyRepository facultyRepository,
                                     RoomRepository roomRepository) {
        this.entryRepository = entryRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.leaveRepository = leaveRepository;
        this.blockoutRepository = blockoutRepository;
        this.emergencyEventRepository = emergencyEventRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.facultyRepository = facultyRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ImpactAnalysisResponse analyzeImpact(String timetableId, LocalDate targetDate) {
        DayOfWeek day = targetDate.getDayOfWeek();
        List<TimetableEntryEntity> allEntries = entryRepository.findByTimetableId(timetableId);
        
        if (allEntries.isEmpty()) {
            return ImpactAnalysisResponse.builder()
                    .affectedClassesCount(0)
                    .affectedFacultyCount(0)
                    .affectedStudentsCount(0)
                    .affectedRoomsCount(0)
                    .affectedClassNames(List.of())
                    .affectedFacultyNames(List.of())
                    .affectedRoomNames(List.of())
                    .build();
        }

        String tenantId = allEntries.get(0).getTenantId();

        // 1. Fetch Approved Leaves on this date
        List<FacultyLeaveEntity> leaves = leaveRepository.findByTenantIdAndLeaveStatus(tenantId, LeaveStatus.APPROVED);
        Set<String> leaveFacultyIds = leaves.stream()
                .filter(l -> !targetDate.isBefore(l.getStartDate()) && !targetDate.isAfter(l.getEndDate()))
                .map(FacultyLeaveEntity::getFacultyId)
                .collect(Collectors.toSet());

        // 2. Fetch Active Room Blockouts
        List<RoomBlockoutEntity> blockouts = blockoutRepository.findByTenantIdAndIsActiveTrue(tenantId);

        // 3. Fetch Active Emergency Closures
        List<EmergencyEventEntity> closures = emergencyEventRepository.findByTenantIdAndIsActiveTrue(tenantId);

        // Cache slots
        Map<String, TimeSlotEntity> timeSlotCache = timeSlotRepository.findByTenantId(tenantId).stream()
                .collect(Collectors.toMap(TimeSlotEntity::getId, s -> s, (s1, s2) -> s1));

        List<TimetableEntryEntity> affectedEntries = new ArrayList<>();

        for (TimetableEntryEntity entry : allEntries) {
            if (entry.getDayOfWeek() != day) {
                continue; // Only inspect classes on the target day of week
            }

            TimeSlotEntity slot = timeSlotCache.get(entry.getTimeSlotId());
            if (slot == null) {
                continue;
            }

            LocalDateTime slotStart = LocalDateTime.of(targetDate, slot.getStartTime());
            LocalDateTime slotEnd = LocalDateTime.of(targetDate, slot.getEndTime());

            // Check A: University Emergency Closure
            boolean isClosed = closures.stream().anyMatch(c -> 
                c.getStartDateTime().isBefore(slotEnd) && c.getEndDateTime().isAfter(slotStart)
            );
            if (isClosed) {
                affectedEntries.add(entry);
                continue;
            }

            // Check B: Faculty Leave
            if (entry.getFacultyId() != null && leaveFacultyIds.contains(entry.getFacultyId())) {
                affectedEntries.add(entry);
                continue;
            }

            // Check C: Room or Laboratory Blockout
            boolean isRoomBlocked = blockouts.stream().anyMatch(b -> {
                String targetId = entry.getRoomId() != null ? entry.getRoomId() : entry.getLaboratoryId();
                String blockedId = b.getRoomId() != null ? b.getRoomId() : b.getLaboratoryId();
                return targetId != null && targetId.equals(blockedId) &&
                        b.getStartDateTime().isBefore(slotEnd) && b.getEndDateTime().isAfter(slotStart);
            });

            if (isRoomBlocked) {
                affectedEntries.add(entry);
            }
        }

        // Fetch names & descriptions
        List<String> classesInfo = new ArrayList<>();
        Set<String> facultyIds = new HashSet<>();
        Set<String> roomIds = new HashSet<>();
        long totalStudents = 0;
        Set<String> processedSections = new HashSet<>();
        Set<String> processedBatches = new HashSet<>();

        for (TimetableEntryEntity e : affectedEntries) {
            String subjectCode = subjectRepository.findById(e.getSubjectId())
                    .map(SubjectEntity::getCode).orElse("Unknown");
            
            classesInfo.add(String.format("%s - Section: %s%s", 
                    subjectCode, 
                    e.getSectionId(), 
                    e.getBatchId() != null ? " (Batch " + e.getBatchId() + ")" : ""));
            
            if (e.getFacultyId() != null) {
                facultyIds.add(e.getFacultyId());
            }
            if (e.getRoomId() != null) {
                roomIds.add(e.getRoomId());
            } else if (e.getLaboratoryId() != null) {
                roomIds.add(e.getLaboratoryId());
            }

            // Student Count computation: avoid double-counting sections/batches
            if (e.getBatchId() != null) {
                if (processedBatches.add(e.getBatchId())) {
                    totalStudents += studentRepository.countByBatchIdAndIsDeletedFalse(e.getBatchId());
                }
            } else {
                if (processedSections.add(e.getSectionId())) {
                    totalStudents += studentRepository.countBySectionIdAndIsDeletedFalse(e.getSectionId());
                }
            }
        }

        List<String> facultyNames = facultyRepository.findAllById(facultyIds).stream()
                .map(FacultyEntity::getFullName).toList();

        List<String> roomNames = roomRepository.findAllById(roomIds).stream()
                .map(RoomEntity::getRoomCode).toList();

        return ImpactAnalysisResponse.builder()
                .affectedClassesCount(affectedEntries.size())
                .affectedFacultyCount(facultyIds.size())
                .affectedStudentsCount((int) totalStudents)
                .affectedRoomsCount(roomIds.size())
                .affectedClassNames(classesInfo)
                .affectedFacultyNames(facultyNames)
                .affectedRoomNames(roomNames)
                .build();
    }
}
