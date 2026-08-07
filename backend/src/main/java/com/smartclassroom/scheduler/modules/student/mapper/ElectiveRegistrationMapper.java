package com.smartclassroom.scheduler.modules.student.mapper;

import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationResponse;
import com.smartclassroom.scheduler.modules.student.entity.StudentElectiveRegistrationEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveGroupEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.ElectiveGroupRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ElectiveRegistrationMapper {

    private final StudentRepository studentRepository;
    private final ElectiveGroupRepository electiveGroupRepository;
    private final SubjectRepository subjectRepository;

    public ElectiveRegistrationMapper(StudentRepository studentRepository, ElectiveGroupRepository electiveGroupRepository, SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.electiveGroupRepository = electiveGroupRepository;
        this.subjectRepository = subjectRepository;
    }

    public ElectiveRegistrationResponse toDto(StudentElectiveRegistrationEntity entity) {
        if (entity == null) return null;

        StudentEntity student = studentRepository.findById(entity.getStudentId()).orElse(null);
        ElectiveGroupEntity group = electiveGroupRepository.findById(entity.getElectiveGroupId()).orElse(null);
        SubjectEntity subject = subjectRepository.findById(entity.getSubjectId()).orElse(null);

        return new ElectiveRegistrationResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getStudentId(),
                student != null ? student.getFullName() : "Unknown Student",
                entity.getCurriculumId(),
                entity.getElectiveGroupId(),
                group != null ? group.getName() : "Unknown Elective Group",
                entity.getSubjectId(),
                subject != null ? subject.getCode() : "N/A",
                subject != null ? subject.getName() : "Unknown Subject",
                entity.getPreferencePriority(),
                entity.getRegistrationStatus(),
                entity.getRemarks(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<ElectiveRegistrationResponse> toDtoList(List<StudentElectiveRegistrationEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
