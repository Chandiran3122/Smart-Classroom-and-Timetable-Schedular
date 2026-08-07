package com.smartclassroom.scheduler.modules.student.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.student.dto.StudentResponse;
import com.smartclassroom.scheduler.modules.student.service.AcademicProgressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/students/progress")
@Tag(name = "Student Academic Progress", description = "Endpoints for semester promotions, academic standing updates, CGPA credit tracking, and graduation processing")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class AcademicProgressController {

    private final AcademicProgressService academicProgressService;

    public AcademicProgressController(AcademicProgressService academicProgressService) {
        this.academicProgressService = academicProgressService;
    }

    @PostMapping("/student/{studentId}/promote")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Promote student to next academic semester")
    public ResponseEntity<ApiResponse<StudentResponse>> promoteStudent(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String studentId,
            @RequestParam String targetSemesterId) {
        StudentResponse response = academicProgressService.promoteStudent(studentId, userDetails.getId(), targetSemesterId);
        return ResponseEntity.ok(ApiResponse.success(response, "Student promoted to target semester successfully", null));
    }

    @PostMapping("/student/{studentId}/graduate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Process student graduation (validates credit threshold)")
    public ResponseEntity<ApiResponse<StudentResponse>> processGraduation(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String studentId) {
        StudentResponse response = academicProgressService.processGraduation(studentId, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Student graduation processed successfully", null));
    }

    @PutMapping("/student/{studentId}/standing")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update CGPA, earned credits, and academic standing")
    public ResponseEntity<ApiResponse<StudentResponse>> updateAcademicStanding(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String studentId,
            @RequestParam(required = false) BigDecimal cgpa,
            @RequestParam(required = false) Integer earnedCredits) {
        StudentResponse response = academicProgressService.updateAcademicStanding(studentId, userDetails.getId(), cgpa, earnedCredits);
        return ResponseEntity.ok(ApiResponse.success(response, "Academic standing and credits updated successfully", null));
    }
}
