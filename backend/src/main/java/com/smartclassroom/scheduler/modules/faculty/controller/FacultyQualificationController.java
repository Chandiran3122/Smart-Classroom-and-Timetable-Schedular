package com.smartclassroom.scheduler.modules.faculty.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyQualificationRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyQualificationResponse;
import com.smartclassroom.scheduler.modules.faculty.service.QualificationService;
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
@RequestMapping("/api/v1/faculty/qualifications")
@Tag(name = "Faculty Qualifications", description = "Endpoints for academic degrees, certifications, and publications")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
public class FacultyQualificationController {

    private final QualificationService qualificationService;

    public FacultyQualificationController(QualificationService qualificationService) {
        this.qualificationService = qualificationService;
    }

    @PostMapping("/faculty/{facultyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    @Operation(summary = "Add qualification degree or certification to faculty member")
    public ResponseEntity<ApiResponse<FacultyQualificationResponse>> addQualification(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId,
            @Valid @RequestBody FacultyQualificationRequest request) {
        FacultyQualificationResponse response = qualificationService.addQualification(facultyId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Qualification added successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    @Operation(summary = "Update qualification details")
    public ResponseEntity<ApiResponse<FacultyQualificationResponse>> updateQualification(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody FacultyQualificationRequest request) {
        FacultyQualificationResponse response = qualificationService.updateQualification(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Qualification updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Delete qualification record")
    public ResponseEntity<ApiResponse<Void>> deleteQualification(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        qualificationService.deleteQualification(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Qualification deleted successfully", null));
    }

    @GetMapping("/faculty/{facultyId}")
    @Operation(summary = "Get all qualifications for a faculty member")
    public ResponseEntity<ApiResponse<List<FacultyQualificationResponse>>> getQualificationsByFaculty(@PathVariable String facultyId) {
        List<FacultyQualificationResponse> response = qualificationService.getQualificationsByFaculty(facultyId);
        return ResponseEntity.ok(ApiResponse.success(response, "Qualifications retrieved successfully", null));
    }
}
