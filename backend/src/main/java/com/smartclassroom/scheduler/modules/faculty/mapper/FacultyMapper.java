package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyResponse;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySummary;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FacultyMapper {

    private final DepartmentRepository departmentRepository;

    public FacultyMapper(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    private String resolveDepartmentName(String departmentId) {
        if (departmentId == null) return "N/A";
        return departmentRepository.findById(departmentId).map(d -> d.getName()).orElse("Unknown Department");
    }

    public FacultyResponse toDto(FacultyEntity entity) {
        if (entity == null) return null;
        return new FacultyResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getEmployeeCode(),
                entity.getFullName(),
                entity.getGender(),
                entity.getDateOfBirth(),
                entity.getEmail(),
                entity.getPhoneNumber(),
                entity.getDesignation(),
                entity.getEmploymentType(),
                entity.getDepartmentId(),
                resolveDepartmentName(entity.getDepartmentId()),
                entity.getInstitutionName(),
                entity.getDateOfJoining(),
                entity.getExperienceYears(),
                entity.getHighestQualification(),
                entity.getSpecialization(),
                entity.getResearchArea(),
                entity.getOfficeRoom(),
                entity.getOfficeExtension(),
                entity.getOfficeHoursJson(),
                entity.getEmploymentStatus(),
                entity.getProfilePhotoUrl(),
                entity.getBiography(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public FacultySummary toSummary(FacultyEntity entity) {
        if (entity == null) return null;
        return new FacultySummary(
                entity.getId(),
                entity.getEmployeeCode(),
                entity.getFullName(),
                entity.getDesignation(),
                entity.getDepartmentId(),
                resolveDepartmentName(entity.getDepartmentId()),
                entity.getEmail(),
                entity.getEmploymentStatus()
        );
    }

    public List<FacultyResponse> toDtoList(List<FacultyEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<FacultySummary> toSummaryList(List<FacultyEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummary).collect(Collectors.toList());
    }
}
