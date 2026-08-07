package com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.entity.SemesterEntity;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.CurriculumMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.CurriculumService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CurriculumServiceImpl implements CurriculumService {

    private final CurriculumRepository curriculumRepository;
    private final CurriculumSubjectRepository curriculumSubjectRepository;
    private final SubjectRepository subjectRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final CurriculumMapper curriculumMapper;
    private final ObjectMapper objectMapper;

    public CurriculumServiceImpl(CurriculumRepository curriculumRepository, CurriculumSubjectRepository curriculumSubjectRepository, SubjectRepository subjectRepository, DepartmentRepository departmentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, CurriculumMapper curriculumMapper, ObjectMapper objectMapper) {
        this.curriculumRepository = curriculumRepository;
        this.curriculumSubjectRepository = curriculumSubjectRepository;
        this.subjectRepository = subjectRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.curriculumMapper = curriculumMapper;
        this.objectMapper = objectMapper;
    }

    private EvaluationSchemeDto parseEvaluationScheme(String json) {
        if (json == null || json.trim().isEmpty()) {
            return new EvaluationSchemeDto();
        }
        try {
            return objectMapper.readValue(json, EvaluationSchemeDto.class);
        } catch (Exception e) {
            return new EvaluationSchemeDto();
        }
    }

    private String serializeEvaluationScheme(EvaluationSchemeDto scheme) {
        if (scheme == null) return null;
        if (scheme.getTotalWeightage() != 100) {
            throw new BadRequestException("Evaluation scheme total weightage must equal exactly 100% (current: " + scheme.getTotalWeightage() + "%)");
        }
        try {
            return objectMapper.writeValueAsString(scheme);
        } catch (Exception e) {
            throw new BadRequestException("Failed to serialize evaluation scheme: " + e.getMessage());
        }
    }

    private CurriculumSubjectResponse mapCurriculumSubject(CurriculumSubjectEntity cs) {
        SubjectEntity subject = subjectRepository.findById(cs.getSubjectId()).orElse(null);
        SemesterEntity semester = semesterRepository.findById(cs.getSemesterId()).orElse(null);

        return new CurriculumSubjectResponse(
                cs.getId(),
                cs.getCurriculumId(),
                cs.getSemesterId(),
                semester != null ? semester.getName() : "Unknown Semester",
                cs.getSemesterNumber(),
                cs.getSubjectId(),
                subject != null ? subject.getCode() : "N/A",
                subject != null ? subject.getName() : "Unknown Subject",
                cs.getCredits(),
                cs.getLectureHours(),
                cs.getTutorialHours(),
                cs.getPracticalHours(),
                cs.getIsMandatory(),
                parseEvaluationScheme(cs.getEvaluationSchemeJson())
        );
    }

    private List<CurriculumSubjectResponse> getSubjectsForCurriculum(String curriculumId) {
        List<CurriculumSubjectEntity> list = curriculumSubjectRepository.findByCurriculumId(curriculumId);
        List<CurriculumSubjectResponse> result = new ArrayList<>();
        for (CurriculumSubjectEntity cs : list) {
            result.add(mapCurriculumSubject(cs));
        }
        return result;
    }

    @Override
    @Transactional
    public CurriculumResponse createCurriculum(String tenantId, String currentUserId, CurriculumCreateRequest request) {
        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (!programRepository.existsById(request.getProgramId())) {
            throw new ResourceNotFoundException("Program not found with ID: " + request.getProgramId());
        }

        String cleanCode = request.getCode().trim().toUpperCase();
        if (curriculumRepository.existsByTenantIdAndCodeAndIsDeletedFalse(tenantId, cleanCode)) {
            throw new BadRequestException("Curriculum code already exists: " + cleanCode);
        }

        if (request.getEffectiveTo() != null && request.getEffectiveFrom().isAfter(request.getEffectiveTo())) {
            throw new BadRequestException("Effective start date must be before effective end date");
        }

        CurriculumEntity entity = CurriculumEntity.builder()
                .tenantId(tenantId)
                .departmentId(request.getDepartmentId())
                .programId(request.getProgramId())
                .code(cleanCode)
                .name(request.getName().trim())
                .academicRegulation(request.getAcademicRegulation().trim())
                .academicYearId(request.getAcademicYearId())
                .effectiveFrom(request.getEffectiveFrom())
                .effectiveTo(request.getEffectiveTo())
                .totalCredits(request.getTotalCredits() != null ? request.getTotalCredits() : 160)
                .status(request.getStatus() != null ? request.getStatus() : CurriculumStatus.ACTIVE)
                .versionNumber(1)
                .description(request.getDescription())
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        CurriculumEntity saved = curriculumRepository.save(entity);
        return curriculumMapper.toDto(saved, List.of());
    }

    @Override
    @Transactional
    public CurriculumResponse updateCurriculum(String id, String currentUserId, CurriculumUpdateRequest request) {
        CurriculumEntity entity = curriculumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted curriculum");
        }

        if (request.getName() != null) entity.setName(request.getName().trim());
        if (request.getAcademicRegulation() != null) entity.setAcademicRegulation(request.getAcademicRegulation().trim());
        if (request.getAcademicYearId() != null) entity.setAcademicYearId(request.getAcademicYearId());
        if (request.getEffectiveFrom() != null) entity.setEffectiveFrom(request.getEffectiveFrom());
        if (request.getEffectiveTo() != null) entity.setEffectiveTo(request.getEffectiveTo());
        if (request.getTotalCredits() != null) entity.setTotalCredits(request.getTotalCredits());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());

        if (entity.getEffectiveTo() != null && entity.getEffectiveFrom().isAfter(entity.getEffectiveTo())) {
            throw new BadRequestException("Effective start date must be before effective end date");
        }

        entity.setVersionNumber(entity.getVersionNumber() + 1);
        entity.setUpdatedBy(currentUserId);
        CurriculumEntity saved = curriculumRepository.save(entity);
        return curriculumMapper.toDto(saved, getSubjectsForCurriculum(id));
    }

    @Override
    @Transactional
    public void softDeleteCurriculum(String id, String currentUserId) {
        CurriculumEntity entity = curriculumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setStatus(CurriculumStatus.ARCHIVED);
        curriculumRepository.save(entity);
    }

    @Override
    @Transactional
    public CurriculumResponse restoreCurriculum(String id, String currentUserId) {
        CurriculumEntity entity = curriculumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + id));

        entity.restore();
        entity.setStatus(CurriculumStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        CurriculumEntity saved = curriculumRepository.save(entity);
        return curriculumMapper.toDto(saved, getSubjectsForCurriculum(id));
    }

    @Override
    @Transactional
    public CurriculumResponse addSubjectToCurriculum(String curriculumId, String currentUserId, CurriculumSubjectRequest request) {
        CurriculumEntity curriculum = curriculumRepository.findById(curriculumId)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + curriculumId));

        SemesterEntity semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new ResourceNotFoundException("Semester not found with ID: " + request.getSemesterId()));

        SubjectEntity subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + request.getSubjectId()));

        if (curriculumSubjectRepository.existsByCurriculumIdAndSubjectId(curriculumId, request.getSubjectId())) {
            throw new BadRequestException("Subject " + subject.getCode() + " is already mapped to this curriculum");
        }

        // Validate semester max credit limit (BR-CURR-01)
        List<CurriculumSubjectEntity> existingSubjects = curriculumSubjectRepository.findByCurriculumIdAndSemesterId(curriculumId, request.getSemesterId());
        int currentSemesterCredits = existingSubjects.stream().mapToInt(CurriculumSubjectEntity::getCredits).sum();
        if (semester.getMaxCredits() != null && (currentSemesterCredits + request.getCredits()) > semester.getMaxCredits()) {
            throw new BadRequestException("Adding subject exceeding semester maximum credit limit (" + semester.getMaxCredits() + " credits)");
        }

        String evalSchemeJson = serializeEvaluationScheme(request.getEvaluationScheme());

        CurriculumSubjectEntity cs = CurriculumSubjectEntity.builder()
                .tenantId(curriculum.getTenantId())
                .curriculumId(curriculumId)
                .semesterId(request.getSemesterId())
                .subjectId(request.getSubjectId())
                .semesterNumber(request.getSemesterNumber())
                .credits(request.getCredits())
                .lectureHours(request.getLectureHours())
                .tutorialHours(request.getTutorialHours() != null ? request.getTutorialHours() : 0)
                .practicalHours(request.getPracticalHours() != null ? request.getPracticalHours() : 0)
                .isMandatory(Boolean.TRUE.equals(request.getIsMandatory()))
                .evaluationSchemeJson(evalSchemeJson)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        curriculumSubjectRepository.save(cs);
        return curriculumMapper.toDto(curriculum, getSubjectsForCurriculum(curriculumId));
    }

    @Override
    @Transactional
    public CurriculumResponse removeSubjectFromCurriculum(String curriculumId, String subjectId, String currentUserId) {
        CurriculumEntity curriculum = curriculumRepository.findById(curriculumId)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + curriculumId));

        if (!curriculumSubjectRepository.existsByCurriculumIdAndSubjectId(curriculumId, subjectId)) {
            throw new ResourceNotFoundException("Subject not mapped in this curriculum");
        }

        curriculumSubjectRepository.deleteByCurriculumIdAndSubjectId(curriculumId, subjectId);
        return curriculumMapper.toDto(curriculum, getSubjectsForCurriculum(curriculumId));
    }

    @Override
    @Transactional(readOnly = true)
    public CurriculumResponse getCurriculumById(String id) {
        CurriculumEntity entity = curriculumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + id));
        return curriculumMapper.toDto(entity, getSubjectsForCurriculum(id));
    }

    @Override
    @Transactional(readOnly = true)
    public CurriculumResponse getCurriculumByCode(String tenantId, String code) {
        CurriculumEntity entity = curriculumRepository.findByTenantIdAndCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with code: " + code));
        return curriculumMapper.toDto(entity, getSubjectsForCurriculum(entity.getId()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CurriculumResponse> getAllCurriculums(String tenantId) {
        List<CurriculumEntity> entities = curriculumRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<CurriculumResponse> result = new ArrayList<>();
        for (CurriculumEntity entity : entities) {
            result.add(curriculumMapper.toDto(entity, getSubjectsForCurriculum(entity.getId())));
        }
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CurriculumResponse> getCurriculumsByProgram(String tenantId, String programId) {
        List<CurriculumEntity> entities = curriculumRepository.findByTenantIdAndProgramIdAndIsDeletedFalse(tenantId, programId);
        List<CurriculumResponse> result = new ArrayList<>();
        for (CurriculumEntity entity : entities) {
            result.add(curriculumMapper.toDto(entity, getSubjectsForCurriculum(entity.getId())));
        }
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CurriculumResponse> searchCurriculums(String tenantId, CurriculumSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "code"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<CurriculumEntity> spec = CurriculumSpecification.build(tenantId, request);

        Page<CurriculumEntity> page = curriculumRepository.findAll(spec, pageable);
        return page.map(entity -> curriculumMapper.toDto(entity, getSubjectsForCurriculum(entity.getId())));
    }
}
