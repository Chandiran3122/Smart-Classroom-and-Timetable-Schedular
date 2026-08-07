package com.smartclassroom.scheduler.modules.student.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentRequest;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentResponse;
import com.smartclassroom.scheduler.modules.student.entity.EnrollmentStatus;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;

import com.smartclassroom.scheduler.modules.student.entity.StudentEnrollmentEntity;
import com.smartclassroom.scheduler.modules.student.mapper.EnrollmentMapper;
import com.smartclassroom.scheduler.modules.student.repository.StudentEnrollmentRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.student.service.EnrollmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final StudentEnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final EnrollmentMapper enrollmentMapper;

    public EnrollmentServiceImpl(StudentEnrollmentRepository enrollmentRepository, StudentRepository studentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, EnrollmentMapper enrollmentMapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.enrollmentMapper = enrollmentMapper;
    }

    @Override
    @Transactional
    public EnrollmentResponse enrollStudentInSemester(String studentId, String currentUserId, EnrollmentRequest request) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (!programRepository.existsById(request.getProgramId())) {
            throw new ResourceNotFoundException("Program not found with ID: " + request.getProgramId());
        }

        if (!semesterRepository.existsById(request.getSemesterId())) {
            throw new ResourceNotFoundException("Semester not found with ID: " + request.getSemesterId());
        }

        if (enrollmentRepository.findByStudentIdAndSemesterId(studentId, request.getSemesterId()).isPresent()) {
            throw new BadRequestException("Student is already enrolled in this semester");
        }

        StudentEnrollmentEntity entity = StudentEnrollmentEntity.builder()
                .tenantId(student.getTenantId())
                .studentId(studentId)
                .programId(request.getProgramId())
                .semesterId(request.getSemesterId())
                .sectionId(request.getSectionId() != null ? request.getSectionId() : student.getSectionId())
                .batchId(request.getBatchId() != null ? request.getBatchId() : student.getBatchId())
                .academicYearId(request.getAcademicYearId())
                .enrollmentDate(request.getEnrollmentDate())
                .enrollmentStatus(request.getEnrollmentStatus() != null ? request.getEnrollmentStatus() : EnrollmentStatus.ENROLLED)
                .registeredCredits(request.getRegisteredCredits() != null ? request.getRegisteredCredits() : 0)
                .completedCredits(0)
                .gpa(BigDecimal.ZERO)
                .remarks(request.getRemarks())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        // Update active student semester ID
        student.setSemesterId(request.getSemesterId());
        if (request.getSectionId() != null) student.setSectionId(request.getSectionId());
        studentRepository.save(student);

        return enrollmentMapper.toDto(enrollmentRepository.save(entity));
    }

    @Override
    @Transactional
    public EnrollmentResponse updateEnrollment(String enrollmentId, String currentUserId, EnrollmentRequest request) {
        StudentEnrollmentEntity entity = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment record not found with ID: " + enrollmentId));

        if (request.getEnrollmentStatus() != null) entity.setEnrollmentStatus(request.getEnrollmentStatus());
        if (request.getRegisteredCredits() != null) entity.setRegisteredCredits(request.getRegisteredCredits());
        if (request.getRemarks() != null) entity.setRemarks(request.getRemarks());

        entity.setUpdatedBy(currentUserId);
        return enrollmentMapper.toDto(enrollmentRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getEnrollmentsByStudent(String studentId) {
        return enrollmentMapper.toDtoList(enrollmentRepository.findByStudentId(studentId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getEnrollmentsBySemester(String semesterId) {
        return enrollmentMapper.toDtoList(enrollmentRepository.findBySemesterId(semesterId));
    }
}
