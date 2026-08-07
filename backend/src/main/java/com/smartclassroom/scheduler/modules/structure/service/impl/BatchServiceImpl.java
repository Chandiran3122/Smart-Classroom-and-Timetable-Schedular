package com.smartclassroom.scheduler.modules.structure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.*;
import com.smartclassroom.scheduler.modules.structure.entity.BatchEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.mapper.BatchMapper;
import com.smartclassroom.scheduler.modules.structure.repository.BatchRepository;
import com.smartclassroom.scheduler.modules.structure.repository.BatchSpecification;
import com.smartclassroom.scheduler.modules.structure.service.BatchService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BatchServiceImpl implements BatchService {

    private final BatchRepository batchRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final BatchMapper batchMapper;

    public BatchServiceImpl(BatchRepository batchRepository, DepartmentRepository departmentRepository, ProgramRepository programRepository, BatchMapper batchMapper) {
        this.batchRepository = batchRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.batchMapper = batchMapper;
    }

    @Override
    @Transactional
    public BatchResponse createBatch(String tenantId, String currentUserId, BatchCreateRequest request) {
        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (!programRepository.existsById(request.getProgramId())) {
            throw new ResourceNotFoundException("Program not found with ID: " + request.getProgramId());
        }

        if (request.getAdmissionYear() >= request.getGraduationYear()) {
            throw new BadRequestException("Admission year must be strictly before graduation year");
        }

        String cleanCode = request.getCode().trim().toUpperCase();
        if (batchRepository.existsByTenantIdAndCodeAndIsDeletedFalse(tenantId, cleanCode)) {
            throw new BadRequestException("Batch code already exists: " + cleanCode);
        }

        BatchEntity entity = BatchEntity.builder()
                .tenantId(tenantId)
                .departmentId(request.getDepartmentId())
                .programId(request.getProgramId())
                .semesterId(request.getSemesterId())
                .sectionId(request.getSectionId())
                .code(cleanCode)
                .name(request.getName().trim())
                .admissionYear(request.getAdmissionYear())
                .graduationYear(request.getGraduationYear())
                .currentStrength(0)
                .maxStrength(request.getMaxStrength() != null ? request.getMaxStrength() : 60)
                .status(request.getStatus() != null ? request.getStatus() : StructureStatus.ACTIVE)
                .description(request.getDescription())
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return batchMapper.toDto(batchRepository.save(entity));
    }

    @Override
    @Transactional
    public BatchResponse updateBatch(String id, String currentUserId, BatchUpdateRequest request) {
        BatchEntity entity = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted batch");
        }

        if (request.getName() != null) entity.setName(request.getName().trim());
        if (request.getGraduationYear() != null) {
            if (request.getGraduationYear() <= entity.getAdmissionYear()) {
                throw new BadRequestException("Graduation year must be after admission year (" + entity.getAdmissionYear() + ")");
            }
            entity.setGraduationYear(request.getGraduationYear());
        }
        if (request.getMaxStrength() != null) {
            if (request.getMaxStrength() < entity.getCurrentStrength()) {
                throw new BadRequestException("Max strength cannot be less than current student strength (" + entity.getCurrentStrength() + ")");
            }
            entity.setMaxStrength(request.getMaxStrength());
        }
        if (request.getStatus() != null) entity.setStatus(request.getStatus());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());

        entity.setUpdatedBy(currentUserId);
        return batchMapper.toDto(batchRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteBatch(String id, String currentUserId) {
        BatchEntity entity = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with ID: " + id));

        if (entity.getCurrentStrength() > 0) {
            throw new BadRequestException("Cannot delete batch with " + entity.getCurrentStrength() + " active students");
        }

        entity.markDeleted(currentUserId);
        entity.setStatus(StructureStatus.INACTIVE);
        batchRepository.save(entity);
    }

    @Override
    @Transactional
    public BatchResponse restoreBatch(String id, String currentUserId) {
        BatchEntity entity = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with ID: " + id));

        entity.restore();
        entity.setStatus(StructureStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return batchMapper.toDto(batchRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public BatchResponse getBatchById(String id) {
        BatchEntity entity = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with ID: " + id));
        return batchMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public BatchResponse getBatchByCode(String tenantId, String code) {
        BatchEntity entity = batchRepository.findByTenantIdAndCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with code: " + code));
        return batchMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BatchResponse> getAllBatches(String tenantId) {
        return batchMapper.toDtoList(batchRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BatchResponse> getBatchesByProgram(String tenantId, String programId) {
        return batchMapper.toDtoList(batchRepository.findByTenantIdAndProgramIdAndIsDeletedFalse(tenantId, programId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BatchResponse> searchBatches(String tenantId, BatchSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "admissionYear"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<BatchEntity> spec = BatchSpecification.build(tenantId, request);

        Page<BatchEntity> page = batchRepository.findAll(spec, pageable);
        return page.map(batchMapper::toDto);
    }
}
