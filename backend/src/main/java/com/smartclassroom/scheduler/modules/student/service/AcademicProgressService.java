package com.smartclassroom.scheduler.modules.student.service;

import com.smartclassroom.scheduler.modules.student.dto.StudentResponse;

import java.math.BigDecimal;

public interface AcademicProgressService {

    StudentResponse promoteStudent(String studentId, String currentUserId, String targetSemesterId);

    StudentResponse processGraduation(String studentId, String currentUserId);

    StudentResponse updateAcademicStanding(String studentId, String currentUserId, BigDecimal cgpa, Integer earnedCredits);
}
