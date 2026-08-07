package com.smartclassroom.scheduler.modules.faculty.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyQualificationRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyQualificationResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyQualificationEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.QualificationMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyQualificationRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.service.QualificationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QualificationServiceImpl implements QualificationService {

    private final FacultyQualificationRepository qualificationRepository;
    private final FacultyRepository facultyRepository;
    private final QualificationMapper qualificationMapper;

    public QualificationServiceImpl(FacultyQualificationRepository qualificationRepository, FacultyRepository facultyRepository, QualificationMapper qualificationMapper) {
        this.qualificationRepository = qualificationRepository;
        this.facultyRepository = facultyRepository;
        this.qualificationMapper = qualificationMapper;
    }

    @Override
    @Transactional
    public FacultyQualificationResponse addQualification(String facultyId, String currentUserId, FacultyQualificationRequest request) {
        FacultyEntity faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));

        FacultyQualificationEntity entity = FacultyQualificationEntity.builder()
                .tenantId(faculty.getTenantId())
                .facultyId(facultyId)
                .qualificationType(request.getQualificationType())
                .degreeName(request.getDegreeName().trim())
                .institutionName(request.getInstitutionName().trim())
                .yearOfPassing(request.getYearOfPassing())
                .specialization(request.getSpecialization())
                .gradeOrGpa(request.getGradeOrGpa())
                .documentUrl(request.getDocumentUrl())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return qualificationMapper.toDto(qualificationRepository.save(entity));
    }

    @Override
    @Transactional
    public FacultyQualificationResponse updateQualification(String id, String currentUserId, FacultyQualificationRequest request) {
        FacultyQualificationEntity entity = qualificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Qualification not found with ID: " + id));

        if (request.getQualificationType() != null) entity.setQualificationType(request.getQualificationType());
        if (request.getDegreeName() != null) entity.setDegreeName(request.getDegreeName().trim());
        if (request.getInstitutionName() != null) entity.setInstitutionName(request.getInstitutionName().trim());
        if (request.getYearOfPassing() != null) entity.setYearOfPassing(request.getYearOfPassing());
        if (request.getSpecialization() != null) entity.setSpecialization(request.getSpecialization());
        if (request.getGradeOrGpa() != null) entity.setGradeOrGpa(request.getGradeOrGpa());
        if (request.getDocumentUrl() != null) entity.setDocumentUrl(request.getDocumentUrl());

        entity.setUpdatedBy(currentUserId);
        return qualificationMapper.toDto(qualificationRepository.save(entity));
    }

    @Override
    @Transactional
    public void deleteQualification(String id, String currentUserId) {
        if (!qualificationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Qualification not found with ID: " + id);
        }
        qualificationRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyQualificationResponse> getQualificationsByFaculty(String facultyId) {
        return qualificationMapper.toDtoList(qualificationRepository.findByFacultyId(facultyId));
    }
}
