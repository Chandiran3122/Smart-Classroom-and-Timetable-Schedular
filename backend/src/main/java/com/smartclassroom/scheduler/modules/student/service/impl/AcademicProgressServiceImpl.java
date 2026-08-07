package com.smartclassroom.scheduler.modules.student.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.StudentResponse;
import com.smartclassroom.scheduler.modules.student.entity.AcademicStanding;
import com.smartclassroom.scheduler.modules.student.entity.StudentAcademicHistoryEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import com.smartclassroom.scheduler.modules.student.mapper.StudentMapper;
import com.smartclassroom.scheduler.modules.student.repository.StudentAcademicHistoryRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.student.service.AcademicProgressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AcademicProgressServiceImpl implements AcademicProgressService {

    private final StudentRepository studentRepository;
    private final SemesterRepository semesterRepository;
    private final StudentAcademicHistoryRepository historyRepository;
    private final StudentMapper studentMapper;

    public AcademicProgressServiceImpl(StudentRepository studentRepository, SemesterRepository semesterRepository, StudentAcademicHistoryRepository historyRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.semesterRepository = semesterRepository;
        this.historyRepository = historyRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    @Transactional
    public StudentResponse promoteStudent(String studentId, String currentUserId, String targetSemesterId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (!semesterRepository.existsById(targetSemesterId)) {
            throw new ResourceNotFoundException("Target semester not found with ID: " + targetSemesterId);
        }

        if (student.getCurrentStatus() != StudentStatus.ACTIVE && student.getCurrentStatus() != StudentStatus.PROMOTED) {
            throw new BadRequestException("Student status must be ACTIVE or PROMOTED to advance semester (current: " + student.getCurrentStatus() + ")");
        }

        String oldSemester = student.getSemesterId();
        student.setSemesterId(targetSemesterId);
        student.setCurrentStatus(StudentStatus.PROMOTED);
        student.setUpdatedBy(currentUserId);

        StudentAcademicHistoryEntity history = StudentAcademicHistoryEntity.builder()
                .tenantId(student.getTenantId())
                .studentId(studentId)
                .eventType("PROMOTION")
                .fromSemesterId(oldSemester)
                .toSemesterId(targetSemesterId)
                .eventDescription("Student promoted to next semester")
                .recordedBy(currentUserId)
                .build();
        historyRepository.save(history);

        return studentMapper.toDto(studentRepository.save(student));
    }

    @Override
    @Transactional
    public StudentResponse processGraduation(String studentId, String currentUserId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (student.getEarnedCredits() < 120) {
            throw new BadRequestException("Student has insufficient earned credits for graduation (current: " + student.getEarnedCredits() + ", minimum: 120)");
        }

        student.setCurrentStatus(StudentStatus.GRADUATED);
        student.setUpdatedBy(currentUserId);

        StudentAcademicHistoryEntity history = StudentAcademicHistoryEntity.builder()
                .tenantId(student.getTenantId())
                .studentId(studentId)
                .eventType("GRADUATION")
                .eventDescription("Student successfully graduated")
                .recordedBy(currentUserId)
                .build();
        historyRepository.save(history);

        return studentMapper.toDto(studentRepository.save(student));
    }

    @Override
    @Transactional
    public StudentResponse updateAcademicStanding(String studentId, String currentUserId, BigDecimal cgpa, Integer earnedCredits) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (cgpa != null) student.setCgpa(cgpa);
        if (earnedCredits != null) student.setEarnedCredits(earnedCredits);

        if (student.getCgpa().compareTo(BigDecimal.valueOf(2.0)) < 0) {
            student.setAcademicStanding(AcademicStanding.ACADEMIC_PROBATION);
        } else if (student.getCgpa().compareTo(BigDecimal.valueOf(3.75)) >= 0) {
            student.setAcademicStanding(AcademicStanding.HONORS);
        } else if (student.getCgpa().compareTo(BigDecimal.valueOf(3.50)) >= 0) {
            student.setAcademicStanding(AcademicStanding.DEANS_LIST);
        } else {
            student.setAcademicStanding(AcademicStanding.GOOD_STANDING);
        }

        student.setUpdatedBy(currentUserId);
        return studentMapper.toDto(studentRepository.save(student));
    }
}
