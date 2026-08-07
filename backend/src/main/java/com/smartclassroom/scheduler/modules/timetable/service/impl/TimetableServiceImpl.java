package com.smartclassroom.scheduler.modules.timetable.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.timetable.dto.*;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import com.smartclassroom.scheduler.modules.timetable.mapper.TimetableMapper;
import com.smartclassroom.scheduler.modules.timetable.model.*;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableSpecification;
import com.smartclassroom.scheduler.modules.timetable.service.TimetableService;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimetableServiceImpl implements TimetableService {

    private final TimetableRepository timetableRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimetableMapper timetableMapper;

    public TimetableServiceImpl(TimetableRepository timetableRepository,
                                TimetableEntryRepository entryRepository,
                                TimetableMapper timetableMapper) {
        this.timetableRepository = timetableRepository;
        this.entryRepository = entryRepository;
        this.timetableMapper = timetableMapper;
    }

    @Override
    @Transactional
    public TimetableResponse createTimetable(String tenantId, String currentUserId, TimetableCreateRequest request) {
        TimetableEntity latestOpt = timetableRepository
                .findTopByTenantIdAndSemesterIdAndSectionIdAndIsDeletedFalseOrderByVersionNumberDesc(
                        tenantId, request.getSemesterId(), request.getSectionId())
                .orElse(null);

        int nextVersion = (latestOpt != null) ? latestOpt.getVersionNumber() + 1 : 1;

        TimetableEntity entity = TimetableEntity.builder()
                .tenantId(tenantId)
                .academicYearId(request.getAcademicYearId())
                .academicTermId(request.getAcademicTermId())
                .departmentId(request.getDepartmentId())
                .programId(request.getProgramId())
                .semesterId(request.getSemesterId())
                .sectionId(request.getSectionId())
                .batchId(request.getBatchId())
                .versionNumber(nextVersion)
                .status(TimetableStatus.DRAFT)
                .generationDate(LocalDateTime.now())
                .generatedBy(currentUserId)
                .isPublished(false)
                .isLocked(false)
                .isDeleted(false)
                .description(request.getDescription())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return timetableMapper.toDto(timetableRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public TimetableResponse getTimetableById(String id) {
        return timetableMapper.toDto(findById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimetableResponse> getTimetablesBySemester(String tenantId, String semesterId) {
        return timetableMapper.toDtoList(timetableRepository.findByTenantIdAndSemesterIdAndIsDeletedFalse(tenantId, semesterId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimetableResponse> getTimetablesBySection(String tenantId, String sectionId) {
        return timetableMapper.toDtoList(timetableRepository.findByTenantIdAndSectionIdAndIsDeletedFalse(tenantId, sectionId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimetableResponse> searchTimetables(String tenantId, TimetableSearchRequest request) {
        Specification<TimetableEntity> spec = TimetableSpecification.buildSearchSpec(
                tenantId, request.getSemesterId(), request.getDepartmentId(), request.getSectionId(), request.getStatus());
        return timetableMapper.toDtoList(timetableRepository.findAll(spec));
    }

    @Override
    @Transactional
    public TimetableResponse publishTimetable(String id, String currentUserId) {
        TimetableEntity entity = findById(id);
        if (entity.getIsLocked()) throw new BadRequestException("Timetable is locked and cannot be published");
        entity.setStatus(TimetableStatus.PUBLISHED);
        entity.setIsPublished(true);
        entity.setUpdatedBy(currentUserId);
        return timetableMapper.toDto(timetableRepository.save(entity));
    }

    @Override
    @Transactional
    public TimetableResponse archiveTimetable(String id, String currentUserId) {
        TimetableEntity entity = findById(id);
        entity.setStatus(TimetableStatus.ARCHIVED);
        entity.setIsPublished(false);
        entity.setUpdatedBy(currentUserId);
        return timetableMapper.toDto(timetableRepository.save(entity));
    }

    @Override
    @Transactional
    public TimetableResponse rollbackTimetable(String id, String currentUserId) {
        TimetableEntity entity = findById(id);
        entity.setStatus(TimetableStatus.DRAFT);
        entity.setIsPublished(false);
        entity.setIsLocked(false);
        entity.setUpdatedBy(currentUserId);
        return timetableMapper.toDto(timetableRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteTimetable(String id, String currentUserId) {
        TimetableEntity entity = findById(id);
        entity.markDeleted(currentUserId);
        entity.setUpdatedBy(currentUserId);
        timetableRepository.save(entity);
    }

    @Override
    @Transactional
    public TimetableResponse lockTimetable(String id, String currentUserId) {
        TimetableEntity entity = findById(id);
        entity.setIsLocked(true);
        entity.setUpdatedBy(currentUserId);
        return timetableMapper.toDto(timetableRepository.save(entity));
    }

    @Override
    @Transactional
    public TimetableResponse unlockTimetable(String id, String currentUserId) {
        TimetableEntity entity = findById(id);
        entity.setIsLocked(false);
        entity.setUpdatedBy(currentUserId);
        return timetableMapper.toDto(timetableRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimetableEntryResponse> getTimetableEntries(String timetableId) {
        return entryRepository.findByTimetableId(timetableId).stream()
                .map(this::mapEntryToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyScheduleModel getFacultySchedule(String timetableId, String facultyId) {
        List<TimetableEntryResponse> entries = entryRepository.findByTimetableIdAndFacultyId(timetableId, facultyId)
                .stream().map(this::mapEntryToResponse).collect(Collectors.toList());
        return FacultyScheduleModel.builder()
                .facultyId(facultyId)
                .totalAssignedHours(entries.size() * 60)
                .entries(entries)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public SectionScheduleModel getSectionSchedule(String timetableId, String sectionId) {
        List<TimetableEntryResponse> entries = entryRepository.findByTimetableIdAndSectionId(timetableId, sectionId)
                .stream().map(this::mapEntryToResponse).collect(Collectors.toList());
        return SectionScheduleModel.builder()
                .sectionId(sectionId)
                .entries(entries)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomScheduleModel getRoomSchedule(String timetableId, String roomId) {
        List<TimetableEntryResponse> entries = entryRepository.findByTimetableIdAndRoomId(timetableId, roomId)
                .stream().map(this::mapEntryToResponse).collect(Collectors.toList());
        return RoomScheduleModel.builder()
                .roomId(roomId)
                .totalOccupiedSlots(entries.size())
                .entries(entries)
                .build();
    }

    private TimetableEntity findById(String id) {
        return timetableRepository.findById(id)
                .filter(t -> !t.getIsDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable not found: " + id));
    }

    private TimetableEntryResponse mapEntryToResponse(TimetableEntryEntity e) {
        TimetableEntryResponse r = new TimetableEntryResponse();
        r.setId(e.getId());
        r.setTimetableId(e.getTimetableId());
        r.setDayOfWeek(e.getDayOfWeek());
        r.setTimeSlotId(e.getTimeSlotId());
        r.setSubjectId(e.getSubjectId());
        r.setFacultyId(e.getFacultyId());
        r.setSectionId(e.getSectionId());
        r.setBatchId(e.getBatchId());
        r.setRoomId(e.getRoomId());
        r.setLaboratoryId(e.getLaboratoryId());
        r.setDurationMinutes(e.getDurationMinutes());
        r.setEntryType(e.getEntryType());
        r.setPriority(e.getPriority());
        return r;
    }
}
