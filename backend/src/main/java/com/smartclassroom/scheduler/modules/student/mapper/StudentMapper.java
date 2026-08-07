package com.smartclassroom.scheduler.modules.student.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.BatchRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.StudentResponse;
import com.smartclassroom.scheduler.modules.student.dto.StudentSummary;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentMapper {

    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final SectionRepository sectionRepository;
    private final BatchRepository batchRepository;
    private final FacultyRepository facultyRepository;

    public StudentMapper(DepartmentRepository departmentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, SectionRepository sectionRepository, BatchRepository batchRepository, FacultyRepository facultyRepository) {
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.sectionRepository = sectionRepository;
        this.batchRepository = batchRepository;
        this.facultyRepository = facultyRepository;
    }

    private String resolveDepartmentName(String id) {
        if (id == null) return "N/A";
        return departmentRepository.findById(id).map(d -> d.getName()).orElse("Unknown Dept");
    }

    private String resolveProgramName(String id) {
        if (id == null) return "N/A";
        return programRepository.findById(id).map(p -> p.getName()).orElse("Unknown Program");
    }

    private String resolveSemesterName(String id) {
        if (id == null) return null;
        return semesterRepository.findById(id).map(s -> s.getName()).orElse("Unknown Semester");
    }

    private String resolveSectionName(String id) {
        if (id == null) return null;
        return sectionRepository.findById(id).map(s -> s.getName()).orElse("Unknown Section");
    }

    private String resolveBatchName(String id) {
        if (id == null) return null;
        return batchRepository.findById(id).map(b -> b.getName()).orElse("Unknown Batch");
    }

    private String resolveFacultyName(String id) {
        if (id == null) return null;
        return facultyRepository.findById(id).map(f -> f.getFullName()).orElse("Unknown Faculty");
    }

    public StudentResponse toDto(StudentEntity entity) {
        if (entity == null) return null;
        return new StudentResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getUniversityRegistrationNumber(),
                entity.getRollNumber(),
                entity.getAdmissionNumber(),
                entity.getFullName(),
                entity.getGender(),
                entity.getDateOfBirth(),
                entity.getBloodGroup(),
                entity.getNationality(),
                entity.getCategory(),
                entity.getEmail(),
                entity.getPhoneNumber(),
                entity.getGuardianName(),
                entity.getGuardianContact(),
                entity.getEmergencyContact(),
                entity.getPermanentAddress(),
                entity.getCommunicationAddress(),
                entity.getAdmissionDate(),
                entity.getCurrentAcademicYearId(),
                entity.getDepartmentId(),
                resolveDepartmentName(entity.getDepartmentId()),
                entity.getProgramId(),
                resolveProgramName(entity.getProgramId()),
                entity.getSemesterId(),
                resolveSemesterName(entity.getSemesterId()),
                entity.getSectionId(),
                resolveSectionName(entity.getSectionId()),
                entity.getBatchId(),
                resolveBatchName(entity.getBatchId()),
                entity.getMentorFacultyId(),
                resolveFacultyName(entity.getMentorFacultyId()),
                entity.getCurrentStatus(),
                entity.getProfilePhotoUrl(),
                entity.getCgpa(),
                entity.getEarnedCredits(),
                entity.getAcademicStanding(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public StudentSummary toSummary(StudentEntity entity) {
        if (entity == null) return null;
        return new StudentSummary(
                entity.getId(),
                entity.getUniversityRegistrationNumber(),
                entity.getRollNumber(),
                entity.getFullName(),
                entity.getProgramId(),
                resolveProgramName(entity.getProgramId()),
                entity.getSemesterId(),
                resolveSemesterName(entity.getSemesterId()),
                entity.getSectionId(),
                resolveSectionName(entity.getSectionId()),
                entity.getCurrentStatus()
        );
    }

    public List<StudentResponse> toDtoList(List<StudentEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<StudentSummary> toSummaryList(List<StudentEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummary).collect(Collectors.toList());
    }
}
