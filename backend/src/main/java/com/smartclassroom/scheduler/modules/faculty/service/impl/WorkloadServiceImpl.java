package com.smartclassroom.scheduler.modules.faculty.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyWorkloadResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.WorkloadMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyWorkloadRepository;
import com.smartclassroom.scheduler.modules.faculty.service.WorkloadService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WorkloadServiceImpl implements WorkloadService {

    private final FacultyWorkloadRepository workloadRepository;
    private final FacultyRepository facultyRepository;
    private final WorkloadMapper workloadMapper;

    public WorkloadServiceImpl(FacultyWorkloadRepository workloadRepository, FacultyRepository facultyRepository, WorkloadMapper workloadMapper) {
        this.workloadRepository = workloadRepository;
        this.facultyRepository = facultyRepository;
        this.workloadMapper = workloadMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyWorkloadResponse getWorkloadByFaculty(String facultyId) {
        FacultyWorkloadEntity entity = workloadRepository.findByFacultyId(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty workload record not found for faculty ID: " + facultyId));
        return workloadMapper.toDto(entity);
    }

    @Override
    @Transactional
    public FacultyWorkloadResponse updateWeeklyHoursBreakdown(String facultyId, String currentUserId, Integer lecture, Integer lab, Integer tutorial, Integer admin, Integer research, Integer mentoring) {
        FacultyWorkloadEntity entity = workloadRepository.findByFacultyId(facultyId)
                .orElseGet(() -> {
                    FacultyEntity faculty = facultyRepository.findById(facultyId)
                            .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));
                    return FacultyWorkloadEntity.builder()
                            .tenantId(faculty.getTenantId())
                            .facultyId(facultyId)
                            .maxWeeklyHours(20)
                            .minWeeklyHours(10)
                            .createdBy(currentUserId)
                            .build();
                });

        if (lecture != null) entity.setLectureHours(lecture);
        if (lab != null) entity.setLabHours(lab);
        if (tutorial != null) entity.setTutorialHours(tutorial);
        if (admin != null) entity.setAdminHours(admin);
        if (research != null) entity.setResearchHours(research);
        if (mentoring != null) entity.setMentoringHours(mentoring);

        entity.recalculate();
        entity.setUpdatedBy(currentUserId);
        return workloadMapper.toDto(workloadRepository.save(entity));
    }

    @Override
    @Transactional
    public FacultyWorkloadResponse setWorkloadBounds(String facultyId, String currentUserId, Integer minWeeklyHours, Integer maxWeeklyHours) {
        FacultyWorkloadEntity entity = workloadRepository.findByFacultyId(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty workload record not found for faculty ID: " + facultyId));

        if (minWeeklyHours != null && maxWeeklyHours != null && minWeeklyHours > maxWeeklyHours) {
            throw new BadRequestException("Minimum weekly hours (" + minWeeklyHours + ") cannot exceed maximum weekly hours (" + maxWeeklyHours + ")");
        }

        if (minWeeklyHours != null) entity.setMinWeeklyHours(minWeeklyHours);
        if (maxWeeklyHours != null) entity.setMaxWeeklyHours(maxWeeklyHours);

        entity.recalculate();
        entity.setUpdatedBy(currentUserId);
        return workloadMapper.toDto(workloadRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyWorkloadResponse> getOverloadedFaculty(String tenantId) {
        return workloadMapper.toDtoList(workloadRepository.findByTenantIdAndIsOverloadedTrue(tenantId));
    }
}
