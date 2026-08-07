package com.smartclassroom.scheduler.modules.student.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentRequest;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentResponse;
import com.smartclassroom.scheduler.modules.student.service.EnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students/enrollments")
@Tag(name = "Student Enrollment Management", description = "Endpoints for program admissions, semester enrollments, re-registrations, and withdrawals")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Enroll student into a semester track")
    public ResponseEntity<ApiResponse<EnrollmentResponse>> enrollStudentInSemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String studentId,
            @Valid @RequestBody EnrollmentRequest request) {
        EnrollmentResponse response = enrollmentService.enrollStudentInSemester(studentId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Student enrolled in semester successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update enrollment record status or credits")
    public ResponseEntity<ApiResponse<EnrollmentResponse>> updateEnrollment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody EnrollmentRequest request) {
        EnrollmentResponse response = enrollmentService.updateEnrollment(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Enrollment record updated successfully", null));
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get all semester enrollments for a student")
    public ResponseEntity<ApiResponse<List<EnrollmentResponse>>> getEnrollmentsByStudent(@PathVariable String studentId) {
        List<EnrollmentResponse> response = enrollmentService.getEnrollmentsByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Student enrollments retrieved", null));
    }

    @GetMapping("/semester/{semesterId}")
    @Operation(summary = "Get all student enrollments for a semester ID")
    public ResponseEntity<ApiResponse<List<EnrollmentResponse>>> getEnrollmentsBySemester(@PathVariable String semesterId) {
        List<EnrollmentResponse> response = enrollmentService.getEnrollmentsBySemester(semesterId);
        return ResponseEntity.ok(ApiResponse.success(response, "Semester enrollments retrieved", null));
    }
}
