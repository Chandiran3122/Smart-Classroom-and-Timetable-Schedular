package com.smartclassroom.scheduler.modules.structure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.*;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.mapper.SectionMapper;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SectionSpecification;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.structure.service.SectionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SectionServiceImpl implements SectionService {

    private final SectionRepository sectionRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final SectionMapper sectionMapper;

    public SectionServiceImpl(SectionRepository sectionRepository, DepartmentRepository departmentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, SectionMapper sectionMapper) {
        this.sectionRepository = sectionRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.sectionMapper = sectionMapper;
    }

    @Override
    @Transactional
    public SectionResponse createSection(String tenantId, String currentUserId, SectionCreateRequest request) {
        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (!programRepository.existsById(request.getProgramId())) {
            throw new ResourceNotFoundException("Program not found with ID: " + request.getProgramId());
        }

        if (!semesterRepository.existsById(request.getSemesterId())) {
            throw new ResourceNotFoundException("Semester not found with ID: " + request.getSemesterId());
        }

        String cleanCode = request.getCode().trim().toUpperCase();
        if (sectionRepository.existsByTenantIdAndCodeAndIsDeletedFalse(tenantId, cleanCode)) {
            throw new BadRequestException("Section code already exists: " + cleanCode);
        }

        SectionEntity entity = SectionEntity.builder()
                .tenantId(tenantId)
                .departmentId(request.getDepartmentId())
                .programId(request.getProgramId())
                .semesterId(request.getSemesterId())
                .academicYearId(request.getAcademicYearId())
                .code(cleanCode)
                .name(request.getName().trim())
                .maxCapacity(request.getMaxCapacity() != null ? request.getMaxCapacity() : 60)
                .currentCapacity(0)
                .status(request.getStatus() != null ? request.getStatus() : StructureStatus.ACTIVE)
                .description(request.getDescription())
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return sectionMapper.toDto(sectionRepository.save(entity));
    }

    @Override
    @Transactional
    public SectionResponse updateSection(String id, String currentUserId, SectionUpdateRequest request) {
        SectionEntity entity = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted section");
        }

        if (request.getName() != null) entity.setName(request.getName().trim());
        if (request.getMaxCapacity() != null) {
            if (request.getMaxCapacity() < entity.getCurrentCapacity()) {
                throw new BadRequestException("Max capacity cannot be less than current student capacity (" + entity.getCurrentCapacity() + ")");
            }
            entity.setMaxCapacity(request.getMaxCapacity());
        }
        if (request.getStatus() != null) entity.setStatus(request.getStatus());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());

        entity.setUpdatedBy(currentUserId);
        return sectionMapper.toDto(sectionRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteSection(String id, String currentUserId) {
        SectionEntity entity = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + id));

        if (entity.getCurrentCapacity() > 0) {
            throw new BadRequestException("Cannot delete section with " + entity.getCurrentCapacity() + " assigned students");
        }

        entity.markDeleted(currentUserId);
        entity.setStatus(StructureStatus.INACTIVE);
        sectionRepository.save(entity);
    }

    @Override
    @Transactional
    public SectionResponse restoreSection(String id, String currentUserId) {
        SectionEntity entity = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + id));

        entity.restore();
        entity.setStatus(StructureStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return sectionMapper.toDto(sectionRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public SectionResponse getSectionById(String id) {
        SectionEntity entity = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + id));
        return sectionMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public SectionResponse getSectionByCode(String tenantId, String code) {
        SectionEntity entity = sectionRepository.findByTenantIdAndCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with code: " + code));
        return sectionMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SectionResponse> getAllSections(String tenantId) {
        return sectionMapper.toDtoList(sectionRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SectionResponse> getSectionsBySemester(String tenantId, String semesterId) {
        return sectionMapper.toDtoList(sectionRepository.findByTenantIdAndSemesterIdAndIsDeletedFalse(tenantId, semesterId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SectionResponse> searchSections(String tenantId, SectionSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "code"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<SectionEntity> spec = SectionSpecification.build(tenantId, request);

        Page<SectionEntity> page = sectionRepository.findAll(spec, pageable);
        return page.map(sectionMapper::toDto);
    }
}
