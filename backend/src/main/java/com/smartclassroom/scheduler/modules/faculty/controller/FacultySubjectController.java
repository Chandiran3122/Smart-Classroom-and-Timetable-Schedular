package com.smartclassroom.scheduler.modules.faculty.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectResponse;
import com.smartclassroom.scheduler.modules.faculty.service.FacultySubjectService;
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
@RequestMapping("/api/v1/faculty/subject-eligibility")
@Tag(name = "Faculty Subject Eligibility", description = "Endpoints for mapping faculty teaching priorities and subject eligibility")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class FacultySubjectController {

    private final FacultySubjectService facultySubjectService;

    public FacultySubjectController(FacultySubjectService facultySubjectService) {
        this.facultySubjectService = facultySubjectService;
    }

    @PostMapping("/faculty/{facultyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Map subject teaching eligibility to faculty member")
    public ResponseEntity<ApiResponse<FacultySubjectResponse>> mapSubjectToFaculty(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId,
            @Valid @RequestBody FacultySubjectRequest request) {
        FacultySubjectResponse response = facultySubjectService.mapSubjectToFaculty(facultyId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Subject mapped to faculty member", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update subject teaching priority or hours limit for faculty")
    public ResponseEntity<ApiResponse<FacultySubjectResponse>> updateFacultySubjectMapping(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody FacultySubjectRequest request) {
        FacultySubjectResponse response = facultySubjectService.updateFacultySubjectMapping(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject mapping updated successfully", null));
    }

    @DeleteMapping("/faculty/{facultyId}/subject/{subjectId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Remove subject mapping from faculty member")
    public ResponseEntity<ApiResponse<Void>> removeSubjectFromFaculty(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId,
            @PathVariable String subjectId) {
        facultySubjectService.removeSubjectFromFaculty(facultyId, subjectId, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Subject mapping removed successfully", null));
    }

    @GetMapping("/faculty/{facultyId}")
    @Operation(summary = "Get all eligible subjects mapped to a faculty member")
    public ResponseEntity<ApiResponse<List<FacultySubjectResponse>>> getSubjectsForFaculty(@PathVariable String facultyId) {
        List<FacultySubjectResponse> response = facultySubjectService.getSubjectsForFaculty(facultyId);
        return ResponseEntity.ok(ApiResponse.success(response, "Subjects for faculty retrieved successfully", null));
    }

    @GetMapping("/subject/{subjectId}")
    @Operation(summary = "Get all eligible faculty members for a subject")
    public ResponseEntity<ApiResponse<List<FacultySubjectResponse>>> getFacultyForSubject(@PathVariable String subjectId) {
        List<FacultySubjectResponse> response = facultySubjectService.getFacultyForSubject(subjectId);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty for subject retrieved successfully", null));
    }
}
