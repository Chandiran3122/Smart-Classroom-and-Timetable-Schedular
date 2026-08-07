package com.smartclassroom.scheduler.modules.student.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.student.dto.MentorAssignmentRequest;
import com.smartclassroom.scheduler.modules.student.dto.MentorAssignmentResponse;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentMentorAssignmentEntity;
import com.smartclassroom.scheduler.modules.student.mapper.StudentMentorMapper;
import com.smartclassroom.scheduler.modules.student.repository.StudentMentorAssignmentRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.student.service.MentorAssignmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MentorAssignmentServiceImpl implements MentorAssignmentService {

    private final StudentMentorAssignmentRepository mentorAssignmentRepository;
    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final StudentMentorMapper studentMentorMapper;

    public MentorAssignmentServiceImpl(StudentMentorAssignmentRepository mentorAssignmentRepository, StudentRepository studentRepository, FacultyRepository facultyRepository, StudentMentorMapper studentMentorMapper) {
        this.mentorAssignmentRepository = mentorAssignmentRepository;
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.studentMentorMapper = studentMentorMapper;
    }

    @Override
    @Transactional
    public MentorAssignmentResponse assignMentorToStudent(String studentId, String currentUserId, MentorAssignmentRequest request) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (!facultyRepository.existsById(request.getFacultyId())) {
            throw new ResourceNotFoundException("Faculty not found with ID: " + request.getFacultyId());
        }

        // Deactivate existing active assignment if present
        Optional<StudentMentorAssignmentEntity> activeOpt = mentorAssignmentRepository.findByStudentIdAndStatus(studentId, "ACTIVE");
        activeOpt.ifPresent(existing -> {
            existing.setStatus("INACTIVE");
            existing.setUpdatedBy(currentUserId);
            mentorAssignmentRepository.save(existing);
        });

        StudentMentorAssignmentEntity entity = StudentMentorAssignmentEntity.builder()
                .tenantId(student.getTenantId())
                .studentId(studentId)
                .facultyId(request.getFacultyId())
                .assignedDate(request.getAssignedDate() != null ? request.getAssignedDate() : LocalDate.now())
                .status("ACTIVE")
                .remarks(request.getRemarks())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        student.setMentorFacultyId(request.getFacultyId());
        studentRepository.save(student);

        return studentMentorMapper.toDto(mentorAssignmentRepository.save(entity));
    }

    @Override
    @Transactional
    public MentorAssignmentResponse updateMentorAssignment(String id, String currentUserId, MentorAssignmentRequest request) {
        StudentMentorAssignmentEntity entity = mentorAssignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mentor assignment not found with ID: " + id));

        if (request.getFacultyId() != null) {
            if (!facultyRepository.existsById(request.getFacultyId())) {
                throw new ResourceNotFoundException("Faculty not found with ID: " + request.getFacultyId());
            }
            entity.setFacultyId(request.getFacultyId());
        }
        if (request.getAssignedDate() != null) entity.setAssignedDate(request.getAssignedDate());
        if (request.getRemarks() != null) entity.setRemarks(request.getRemarks());

        entity.setUpdatedBy(currentUserId);
        return studentMentorMapper.toDto(mentorAssignmentRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorAssignmentResponse> getMentorForStudent(String studentId) {
        return studentMentorMapper.toDtoList(mentorAssignmentRepository.findByStudentIdAndStatus(studentId, "ACTIVE").stream().toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorAssignmentResponse> getStudentsForMentor(String facultyId) {
        return studentMentorMapper.toDtoList(mentorAssignmentRepository.findByFacultyIdAndStatus(facultyId, "ACTIVE"));
    }
}
