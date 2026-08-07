package com.smartclassroom.scheduler.modules.student.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationRequest;
import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationResponse;
import com.smartclassroom.scheduler.modules.student.entity.ElectiveRegistrationStatus;
import com.smartclassroom.scheduler.modules.student.entity.StudentElectiveRegistrationEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.mapper.ElectiveRegistrationMapper;
import com.smartclassroom.scheduler.modules.student.repository.StudentElectiveRegistrationRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.student.service.ElectiveRegistrationService;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveGroupEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.ElectiveGroupRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ElectiveRegistrationServiceImpl implements ElectiveRegistrationService {

    private final StudentElectiveRegistrationRepository electiveRegistrationRepository;
    private final StudentRepository studentRepository;
    private final ElectiveGroupRepository electiveGroupRepository;
    private final SubjectRepository subjectRepository;
    private final ElectiveRegistrationMapper electiveRegistrationMapper;

    public ElectiveRegistrationServiceImpl(StudentElectiveRegistrationRepository electiveRegistrationRepository, StudentRepository studentRepository, ElectiveGroupRepository electiveGroupRepository, SubjectRepository subjectRepository, ElectiveRegistrationMapper electiveRegistrationMapper) {
        this.electiveRegistrationRepository = electiveRegistrationRepository;
        this.studentRepository = studentRepository;
        this.electiveGroupRepository = electiveGroupRepository;
        this.subjectRepository = subjectRepository;
        this.electiveRegistrationMapper = electiveRegistrationMapper;
    }

    @Override
    @Transactional
    public ElectiveRegistrationResponse registerElective(String studentId, String currentUserId, ElectiveRegistrationRequest request) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        ElectiveGroupEntity group = electiveGroupRepository.findById(request.getElectiveGroupId())
                .orElseThrow(() -> new ResourceNotFoundException("Elective group not found with ID: " + request.getElectiveGroupId()));

        if (!subjectRepository.existsById(request.getSubjectId())) {
            throw new ResourceNotFoundException("Subject not found with ID: " + request.getSubjectId());
        }

        if (electiveRegistrationRepository.existsByStudentIdAndElectiveGroupIdAndSubjectId(studentId, request.getElectiveGroupId(), request.getSubjectId())) {
            throw new BadRequestException("Student has already registered for this subject in the elective group");
        }

        // Validate max selection limits per elective group
        List<StudentElectiveRegistrationEntity> currentRegs = electiveRegistrationRepository.findByStudentId(studentId);
        long countInGroup = currentRegs.stream().filter(r -> r.getElectiveGroupId().equals(request.getElectiveGroupId())).count();
        if (group.getMaximumSelection() != null && countInGroup >= group.getMaximumSelection()) {
            throw new BadRequestException("Elective group maximum selection limit (" + group.getMaximumSelection() + ") exceeded");
        }

        StudentElectiveRegistrationEntity entity = StudentElectiveRegistrationEntity.builder()
                .tenantId(student.getTenantId())
                .studentId(studentId)
                .curriculumId(request.getCurriculumId())
                .electiveGroupId(request.getElectiveGroupId())
                .subjectId(request.getSubjectId())
                .preferencePriority(request.getPreferencePriority() != null ? request.getPreferencePriority() : 1)
                .registrationStatus(ElectiveRegistrationStatus.APPROVED)
                .remarks(request.getRemarks())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return electiveRegistrationMapper.toDto(electiveRegistrationRepository.save(entity));
    }

    @Override
    @Transactional
    public void cancelElectiveRegistration(String studentId, String electiveGroupId, String subjectId, String currentUserId) {
        if (!electiveRegistrationRepository.existsByStudentIdAndElectiveGroupIdAndSubjectId(studentId, electiveGroupId, subjectId)) {
            throw new ResourceNotFoundException("Elective registration record not found");
        }
        electiveRegistrationRepository.deleteByStudentIdAndElectiveGroupIdAndSubjectId(studentId, electiveGroupId, subjectId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ElectiveRegistrationResponse> getElectiveRegistrationsForStudent(String studentId) {
        return electiveRegistrationMapper.toDtoList(electiveRegistrationRepository.findByStudentId(studentId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ElectiveRegistrationResponse> getRegistrationsByElectiveGroup(String electiveGroupId) {
        return electiveRegistrationMapper.toDtoList(electiveRegistrationRepository.findByElectiveGroupId(electiveGroupId));
    }
}
