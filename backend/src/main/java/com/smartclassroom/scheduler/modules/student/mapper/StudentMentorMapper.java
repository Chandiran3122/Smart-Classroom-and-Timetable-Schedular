package com.smartclassroom.scheduler.modules.student.mapper;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.student.dto.MentorAssignmentResponse;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentMentorAssignmentEntity;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentMentorMapper {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;

    public StudentMentorMapper(StudentRepository studentRepository, FacultyRepository facultyRepository) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
    }

    public MentorAssignmentResponse toDto(StudentMentorAssignmentEntity entity) {
        if (entity == null) return null;

        StudentEntity student = studentRepository.findById(entity.getStudentId()).orElse(null);
        FacultyEntity faculty = facultyRepository.findById(entity.getFacultyId()).orElse(null);

        return new MentorAssignmentResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getStudentId(),
                student != null ? student.getFullName() : "Unknown Student",
                entity.getFacultyId(),
                faculty != null ? faculty.getFullName() : "Unknown Faculty",
                entity.getAssignedDate(),
                entity.getStatus(),
                entity.getRemarks(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<MentorAssignmentResponse> toDtoList(List<StudentMentorAssignmentEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
