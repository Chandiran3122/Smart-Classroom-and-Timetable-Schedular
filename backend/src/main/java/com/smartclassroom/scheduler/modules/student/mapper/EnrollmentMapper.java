package com.smartclassroom.scheduler.modules.student.mapper;

import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.BatchRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentResponse;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEnrollmentEntity;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EnrollmentMapper {

    private final StudentRepository studentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final SectionRepository sectionRepository;
    private final BatchRepository batchRepository;

    public EnrollmentMapper(StudentRepository studentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, SectionRepository sectionRepository, BatchRepository batchRepository) {
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.sectionRepository = sectionRepository;
        this.batchRepository = batchRepository;
    }

    public EnrollmentResponse toDto(StudentEnrollmentEntity entity) {
        if (entity == null) return null;

        StudentEntity student = studentRepository.findById(entity.getStudentId()).orElse(null);

        return new EnrollmentResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getStudentId(),
                student != null ? student.getFullName() : "Unknown Student",
                entity.getProgramId(),
                programRepository.findById(entity.getProgramId()).map(p -> p.getName()).orElse("Unknown Program"),
                entity.getSemesterId(),
                semesterRepository.findById(entity.getSemesterId()).map(s -> s.getName()).orElse("Unknown Semester"),
                entity.getSectionId(),
                entity.getSectionId() != null ? sectionRepository.findById(entity.getSectionId()).map(s -> s.getName()).orElse("Unknown Section") : null,
                entity.getBatchId(),
                entity.getBatchId() != null ? batchRepository.findById(entity.getBatchId()).map(b -> b.getName()).orElse("Unknown Batch") : null,
                entity.getAcademicYearId(),
                entity.getEnrollmentDate(),
                entity.getEnrollmentStatus(),
                entity.getRegisteredCredits(),
                entity.getCompletedCredits(),
                entity.getGpa(),
                entity.getRemarks(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<EnrollmentResponse> toDtoList(List<StudentEnrollmentEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
