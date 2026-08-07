package com.smartclassroom.scheduler.modules.student.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import com.smartclassroom.scheduler.modules.structure.repository.BatchRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.*;
import com.smartclassroom.scheduler.modules.student.entity.*;
import com.smartclassroom.scheduler.modules.student.mapper.StudentMapper;
import com.smartclassroom.scheduler.modules.student.repository.*;
import com.smartclassroom.scheduler.modules.student.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final SectionRepository sectionRepository;
    private final BatchRepository batchRepository;
    private final StudentAcademicHistoryRepository historyRepository;
    private final StudentElectiveRegistrationRepository electiveRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentRepository studentRepository, DepartmentRepository departmentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, SectionRepository sectionRepository, BatchRepository batchRepository, StudentAcademicHistoryRepository historyRepository, StudentElectiveRegistrationRepository electiveRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.sectionRepository = sectionRepository;
        this.batchRepository = batchRepository;
        this.historyRepository = historyRepository;
        this.electiveRepository = electiveRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    @Transactional
    public StudentResponse createStudent(String tenantId, String currentUserId, StudentCreateRequest request) {
        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (!programRepository.existsById(request.getProgramId())) {
            throw new ResourceNotFoundException("Program not found with ID: " + request.getProgramId());
        }

        String regNo = request.getUniversityRegistrationNumber().trim().toUpperCase();
        if (studentRepository.existsByTenantIdAndUniversityRegistrationNumberAndIsDeletedFalse(tenantId, regNo)) {
            throw new BadRequestException("Registration number already registered: " + regNo);
        }

        String rollNo = request.getRollNumber().trim().toUpperCase();
        if (studentRepository.existsByTenantIdAndRollNumberAndIsDeletedFalse(tenantId, rollNo)) {
            throw new BadRequestException("Roll number already assigned: " + rollNo);
        }

        String admNo = request.getAdmissionNumber().trim().toUpperCase();
        if (studentRepository.existsByTenantIdAndAdmissionNumberAndIsDeletedFalse(tenantId, admNo)) {
            throw new BadRequestException("Admission number already exists: " + admNo);
        }

        String email = request.getEmail().trim().toLowerCase();
        if (studentRepository.existsByTenantIdAndEmailAndIsDeletedFalse(tenantId, email)) {
            throw new BadRequestException("Student email already registered: " + email);
        }

        // Section capacity validation
        if (request.getSectionId() != null) {
            SectionEntity section = sectionRepository.findById(request.getSectionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + request.getSectionId()));
            long count = studentRepository.countBySectionIdAndIsDeletedFalse(request.getSectionId());
            if (section.getMaxCapacity() != null && count >= section.getMaxCapacity()) {
                throw new BadRequestException("Section " + section.getName() + " has reached maximum capacity (" + section.getMaxCapacity() + " students)");
            }
        }

        StudentEntity entity = StudentEntity.builder()
                .tenantId(tenantId)
                .universityRegistrationNumber(regNo)
                .rollNumber(rollNo)
                .admissionNumber(admNo)
                .fullName(request.getFullName().trim())
                .gender(request.getGender())
                .dateOfBirth(request.getDateOfBirth())
                .bloodGroup(request.getBloodGroup())
                .nationality(request.getNationality() != null ? request.getNationality() : "Indian")
                .category(request.getCategory() != null ? request.getCategory() : "GENERAL")
                .email(email)
                .phoneNumber(request.getPhoneNumber())
                .guardianName(request.getGuardianName())
                .guardianContact(request.getGuardianContact())
                .emergencyContact(request.getEmergencyContact())
                .permanentAddress(request.getPermanentAddress())
                .communicationAddress(request.getCommunicationAddress())
                .admissionDate(request.getAdmissionDate())
                .currentAcademicYearId(request.getCurrentAcademicYearId())
                .departmentId(request.getDepartmentId())
                .programId(request.getProgramId())
                .semesterId(request.getSemesterId())
                .sectionId(request.getSectionId())
                .batchId(request.getBatchId())
                .mentorFacultyId(request.getMentorFacultyId())
                .currentStatus(request.getCurrentStatus() != null ? request.getCurrentStatus() : StudentStatus.ACTIVE)
                .profilePhotoUrl(request.getProfilePhotoUrl())
                .cgpa(BigDecimal.ZERO)
                .earnedCredits(0)
                .academicStanding(AcademicStanding.GOOD_STANDING)
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        StudentEntity saved = studentRepository.save(entity);

        // Record history event
        StudentAcademicHistoryEntity history = StudentAcademicHistoryEntity.builder()
                .tenantId(tenantId)
                .studentId(saved.getId())
                .eventType("ADMISSION")
                .toSemesterId(saved.getSemesterId())
                .toSectionId(saved.getSectionId())
                .eventDescription("Student admitted into program")
                .recordedBy(currentUserId)
                .build();
        historyRepository.save(history);

        return studentMapper.toDto(saved);
    }

    @Override
    @Transactional
    public StudentResponse updateStudent(String id, String currentUserId, StudentUpdateRequest request) {
        StudentEntity entity = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted student profile");
        }

        if (request.getFullName() != null) entity.setFullName(request.getFullName().trim());
        if (request.getGender() != null) entity.setGender(request.getGender());
        if (request.getDateOfBirth() != null) entity.setDateOfBirth(request.getDateOfBirth());
        if (request.getBloodGroup() != null) entity.setBloodGroup(request.getBloodGroup());
        if (request.getNationality() != null) entity.setNationality(request.getNationality());
        if (request.getCategory() != null) entity.setCategory(request.getCategory());
        if (request.getPhoneNumber() != null) entity.setPhoneNumber(request.getPhoneNumber());
        if (request.getGuardianName() != null) entity.setGuardianName(request.getGuardianName());
        if (request.getGuardianContact() != null) entity.setGuardianContact(request.getGuardianContact());
        if (request.getEmergencyContact() != null) entity.setEmergencyContact(request.getEmergencyContact());
        if (request.getPermanentAddress() != null) entity.setPermanentAddress(request.getPermanentAddress());
        if (request.getCommunicationAddress() != null) entity.setCommunicationAddress(request.getCommunicationAddress());
        if (request.getMentorFacultyId() != null) entity.setMentorFacultyId(request.getMentorFacultyId());
        if (request.getCurrentStatus() != null) entity.setCurrentStatus(request.getCurrentStatus());
        if (request.getProfilePhotoUrl() != null) entity.setProfilePhotoUrl(request.getProfilePhotoUrl());

        entity.setUpdatedBy(currentUserId);
        return studentMapper.toDto(studentRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteStudent(String id, String currentUserId) {
        StudentEntity entity = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setCurrentStatus(StudentStatus.WITHDRAWN);
        studentRepository.save(entity);
    }

    @Override
    @Transactional
    public StudentResponse restoreStudent(String id, String currentUserId) {
        StudentEntity entity = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));

        entity.restore();
        entity.setCurrentStatus(StudentStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return studentMapper.toDto(studentRepository.save(entity));
    }

    @Override
    @Transactional
    public StudentResponse updateStudentStatus(String id, String currentUserId, StudentStatus status) {
        StudentEntity entity = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));

        entity.setCurrentStatus(status);
        entity.setUpdatedBy(currentUserId);
        return studentMapper.toDto(studentRepository.save(entity));
    }

    @Override
    @Transactional
    public StudentResponse allocateSection(String studentId, String currentUserId, String sectionId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        SectionEntity section = sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + sectionId));

        long count = studentRepository.countBySectionIdAndIsDeletedFalse(sectionId);
        if (section.getMaxCapacity() != null && count >= section.getMaxCapacity()) {
            throw new BadRequestException("Section " + section.getName() + " capacity exceeded (" + section.getMaxCapacity() + " max)");
        }

        String oldSection = student.getSectionId();
        student.setSectionId(sectionId);
        student.setUpdatedBy(currentUserId);

        StudentAcademicHistoryEntity history = StudentAcademicHistoryEntity.builder()
                .tenantId(student.getTenantId())
                .studentId(studentId)
                .eventType("SECTION_CHANGE")
                .fromSectionId(oldSection)
                .toSectionId(sectionId)
                .eventDescription("Student re-allocated to section " + section.getName())
                .recordedBy(currentUserId)
                .build();
        historyRepository.save(history);

        return studentMapper.toDto(studentRepository.save(student));
    }

    @Override
    @Transactional
    public StudentResponse allocateBatch(String studentId, String currentUserId, String batchId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (!batchRepository.existsById(batchId)) {
            throw new ResourceNotFoundException("Batch not found with ID: " + batchId);
        }

        student.setBatchId(batchId);
        student.setUpdatedBy(currentUserId);
        return studentMapper.toDto(studentRepository.save(student));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(String id) {
        StudentEntity entity = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));
        return studentMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentByRegNumber(String tenantId, String regNumber) {
        StudentEntity entity = studentRepository.findByTenantIdAndUniversityRegistrationNumberAndIsDeletedFalse(tenantId, regNumber.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with registration number: " + regNumber));
        return studentMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentByRollNumber(String tenantId, String rollNumber) {
        StudentEntity entity = studentRepository.findByTenantIdAndRollNumberAndIsDeletedFalse(tenantId, rollNumber.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with roll number: " + rollNumber));
        return studentMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents(String tenantId) {
        return studentMapper.toDtoList(studentRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getStudentsBySection(String tenantId, String sectionId) {
        return studentMapper.toDtoList(studentRepository.findByTenantIdAndSectionIdAndIsDeletedFalse(tenantId, sectionId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> searchStudents(String tenantId, StudentSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "rollNumber"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<StudentEntity> spec = StudentSpecification.build(tenantId, request);

        Page<StudentEntity> page = studentRepository.findAll(spec, pageable);
        return page.map(studentMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentTimetableProfile getStudentTimetableProfile(String studentId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        List<StudentElectiveRegistrationEntity> electives = electiveRepository.findByStudentId(studentId);
        List<String> electiveSubjectIds = electives.stream().map(StudentElectiveRegistrationEntity::getSubjectId).collect(Collectors.toList());

        return StudentTimetableProfile.builder()
                .studentId(studentId)
                .rollNumber(student.getRollNumber())
                .programId(student.getProgramId())
                .semesterId(student.getSemesterId())
                .sectionId(student.getSectionId())
                .batchId(student.getBatchId())
                .registeredElectiveSubjectIds(electiveSubjectIds)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentConstraintModel getStudentConstraintModel(String studentId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        return StudentConstraintModel.builder()
                .studentId(studentId)
                .sectionId(student.getSectionId())
                .timetableProfile(getStudentTimetableProfile(studentId))
                .isEligibleForScheduling(student.getCurrentStatus() == StudentStatus.ACTIVE)
                .build();
    }
}
