package com.smartclassroom.scheduler.modules.student.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationRequest;
import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationResponse;
import com.smartclassroom.scheduler.modules.student.service.ElectiveRegistrationService;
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
@RequestMapping("/api/v1/students/electives")
@Tag(name = "Student Elective Registration", description = "Endpoints for student elective choices, bidding priority, and group registration limit enforcement")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'STUDENT')")
public class ElectiveRegistrationController {

    private final ElectiveRegistrationService electiveRegistrationService;

    public ElectiveRegistrationController(ElectiveRegistrationService electiveRegistrationService) {
        this.electiveRegistrationService = electiveRegistrationService;
    }

    @PostMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'STUDENT')")
    @Operation(summary = "Register an elective subject choice for a student")
    public ResponseEntity<ApiResponse<ElectiveRegistrationResponse>> registerElective(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String studentId,
            @Valid @RequestBody ElectiveRegistrationRequest request) {
        ElectiveRegistrationResponse response = electiveRegistrationService.registerElective(studentId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Elective registered successfully", null));
    }

    @DeleteMapping("/student/{studentId}/group/{groupId}/subject/{subjectId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'STUDENT')")
    @Operation(summary = "Cancel an elective subject registration")
    public ResponseEntity<ApiResponse<Void>> cancelElectiveRegistration(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String studentId,
            @PathVariable String groupId,
            @PathVariable String subjectId) {
        electiveRegistrationService.cancelElectiveRegistration(studentId, groupId, subjectId, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Elective registration cancelled successfully", null));
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get all registered electives for a student")
    public ResponseEntity<ApiResponse<List<ElectiveRegistrationResponse>>> getElectiveRegistrationsForStudent(@PathVariable String studentId) {
        List<ElectiveRegistrationResponse> response = electiveRegistrationService.getElectiveRegistrationsForStudent(studentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Student elective registrations retrieved", null));
    }

    @GetMapping("/group/{groupId}")
    @Operation(summary = "Get all student registrations for an elective group ID")
    public ResponseEntity<ApiResponse<List<ElectiveRegistrationResponse>>> getRegistrationsByElectiveGroup(@PathVariable String groupId) {
        List<ElectiveRegistrationResponse> response = electiveRegistrationService.getRegistrationsByElectiveGroup(groupId);
        return ResponseEntity.ok(ApiResponse.success(response, "Elective group registrations retrieved", null));
    }
}
