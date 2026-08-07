package com.smartclassroom.scheduler.modules.student.service;

import com.smartclassroom.scheduler.modules.student.dto.*;
import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {

    StudentResponse createStudent(String tenantId, String currentUserId, StudentCreateRequest request);

    StudentResponse updateStudent(String id, String currentUserId, StudentUpdateRequest request);

    void softDeleteStudent(String id, String currentUserId);

    StudentResponse restoreStudent(String id, String currentUserId);

    StudentResponse updateStudentStatus(String id, String currentUserId, StudentStatus status);

    StudentResponse allocateSection(String studentId, String currentUserId, String sectionId);

    StudentResponse allocateBatch(String studentId, String currentUserId, String batchId);

    StudentResponse getStudentById(String id);

    StudentResponse getStudentByRegNumber(String tenantId, String regNumber);

    StudentResponse getStudentByRollNumber(String tenantId, String rollNumber);

    List<StudentResponse> getAllStudents(String tenantId);

    List<StudentResponse> getStudentsBySection(String tenantId, String sectionId);

    Page<StudentResponse> searchStudents(String tenantId, StudentSearchRequest request);

    // AI Scheduling Matrix Exporters (Sections 8 & 21)
    StudentTimetableProfile getStudentTimetableProfile(String studentId);

    StudentConstraintModel getStudentConstraintModel(String studentId);
}
