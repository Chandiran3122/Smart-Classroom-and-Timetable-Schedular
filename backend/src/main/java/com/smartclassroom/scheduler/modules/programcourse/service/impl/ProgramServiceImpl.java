package com.smartclassroom.scheduler.modules.programcourse.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.DependencyExistsException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.dto.*;
import com.smartclassroom.scheduler.modules.programcourse.entity.DurationUnit;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramEntity;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramLevel;
import com.smartclassroom.scheduler.modules.programcourse.mapper.ProgramMapper;
import com.smartclassroom.scheduler.modules.programcourse.repository.CourseRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramSpecification;
import com.smartclassroom.scheduler.modules.programcourse.service.ProgramService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProgramServiceImpl implements ProgramService {

    private final ProgramRepository programRepository;
    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramMapper programMapper;

    public ProgramServiceImpl(ProgramRepository programRepository, CourseRepository courseRepository, DepartmentRepository departmentRepository, ProgramMapper programMapper) {
        this.programRepository = programRepository;
        this.courseRepository = courseRepository;
        this.departmentRepository = departmentRepository;
        this.programMapper = programMapper;
    }

    @Override
    @Transactional
    public ProgramResponse createProgram(String tenantId, String currentUserId, ProgramCreateRequest request) {
        String cleanCode = request.getCode().trim().toUpperCase();

        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (programRepository.existsByTenantIdAndCodeAndIsDeletedFalse(tenantId, cleanCode)) {
            throw new BadRequestException("Program code already exists: " + cleanCode);
        }

        if (programRepository.existsByTenantIdAndNameAndIsDeletedFalse(tenantId, request.getName().trim())) {
            throw new BadRequestException("Program name already exists: " + request.getName());
        }

        ProgramEntity entity = ProgramEntity.builder()
                .tenantId(tenantId)
                .departmentId(request.getDepartmentId())
                .code(cleanCode)
                .name(request.getName().trim())
                .shortName(request.getShortName())
                .description(request.getDescription())
                .programLevel(request.getProgramLevel() != null ? request.getProgramLevel() : ProgramLevel.UG)
                .duration(request.getDuration() != null ? request.getDuration() : 4)
                .durationUnit(request.getDurationUnit() != null ? request.getDurationUnit() : DurationUnit.YEARS)
                .creditsRequired(request.getCreditsRequired() != null ? request.getCreditsRequired() : 160)
                .coordinatorUserId(request.getCoordinatorUserId())
                .status(request.getStatus() != null ? request.getStatus() : ProgramCourseStatus.ACTIVE)
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return programMapper.toDto(programRepository.save(entity));
    }

    @Override
    @Transactional
    public ProgramResponse updateProgram(String id, String currentUserId, ProgramUpdateRequest request) {
        ProgramEntity entity = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted program");
        }

        if (request.getDepartmentId() != null && !departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (request.getName() != null && !request.getName().trim().equalsIgnoreCase(entity.getName())) {
            if (programRepository.existsByTenantIdAndNameAndIsDeletedFalse(entity.getTenantId(), request.getName().trim())) {
                throw new BadRequestException("Program name already exists: " + request.getName());
            }
            entity.setName(request.getName().trim());
        }

        if (request.getDepartmentId() != null) entity.setDepartmentId(request.getDepartmentId());
        if (request.getShortName() != null) entity.setShortName(request.getShortName());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getProgramLevel() != null) entity.setProgramLevel(request.getProgramLevel());
        if (request.getDuration() != null) entity.setDuration(request.getDuration());
        if (request.getDurationUnit() != null) entity.setDurationUnit(request.getDurationUnit());
        if (request.getCreditsRequired() != null) entity.setCreditsRequired(request.getCreditsRequired());
        if (request.getCoordinatorUserId() != null) entity.setCoordinatorUserId(request.getCoordinatorUserId());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        entity.setUpdatedBy(currentUserId);
        return programMapper.toDto(programRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteProgram(String id, String currentUserId) {
        ProgramEntity entity = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + id));

        if (entity.getIsDeleted()) {
            return;
        }

        long activeCourseCount = courseRepository.countByProgramIdAndIsDeletedFalse(id);
        if (activeCourseCount > 0) {
            throw new DependencyExistsException("Cannot delete program with " + activeCourseCount + " active courses linked");
        }

        entity.markDeleted(currentUserId);
        entity.setStatus(ProgramCourseStatus.INACTIVE);
        programRepository.save(entity);
    }

    @Override
    @Transactional
    public ProgramResponse restoreProgram(String id, String currentUserId) {
        ProgramEntity entity = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + id));

        entity.restore();
        entity.setStatus(ProgramCourseStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return programMapper.toDto(programRepository.save(entity));
    }

    @Override
    @Transactional
    public ProgramResponse activateProgram(String id, String currentUserId) {
        ProgramEntity entity = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + id));

        entity.setStatus(ProgramCourseStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return programMapper.toDto(programRepository.save(entity));
    }

    @Override
    @Transactional
    public ProgramResponse deactivateProgram(String id, String currentUserId) {
        ProgramEntity entity = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + id));

        entity.setStatus(ProgramCourseStatus.INACTIVE);
        entity.setUpdatedBy(currentUserId);
        return programMapper.toDto(programRepository.save(entity));
    }

    @Override
    @Transactional
    public ProgramResponse archiveProgram(String id, String currentUserId) {
        ProgramEntity entity = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + id));

        entity.setStatus(ProgramCourseStatus.ARCHIVED);
        entity.setUpdatedBy(currentUserId);
        return programMapper.toDto(programRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public ProgramResponse getProgramById(String id) {
        ProgramEntity entity = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + id));
        return programMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ProgramResponse getProgramByCode(String tenantId, String code) {
        ProgramEntity entity = programRepository.findByTenantIdAndCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with code: " + code));
        return programMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProgramResponse> getAllPrograms(String tenantId) {
        return programMapper.toDtoList(programRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProgramResponse> getProgramsByDepartment(String tenantId, String departmentId) {
        return programMapper.toDtoList(programRepository.findByTenantIdAndDepartmentIdAndIsDeletedFalse(tenantId, departmentId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProgramResponse> searchPrograms(String tenantId, ProgramSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "createdAt"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<ProgramEntity> spec = ProgramSpecification.build(tenantId, request);

        Page<ProgramEntity> page = programRepository.findAll(spec, pageable);
        return page.map(programMapper::toDto);
    }
}
