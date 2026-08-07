package com.smartclassroom.scheduler.modules.student.service;

import com.smartclassroom.scheduler.modules.student.dto.EnrollmentRequest;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentResponse;

import java.util.List;

public interface EnrollmentService {

    EnrollmentResponse enrollStudentInSemester(String studentId, String currentUserId, EnrollmentRequest request);

    EnrollmentResponse updateEnrollment(String enrollmentId, String currentUserId, EnrollmentRequest request);

    List<EnrollmentResponse> getEnrollmentsByStudent(String studentId);

    List<EnrollmentResponse> getEnrollmentsBySemester(String semesterId);
}
