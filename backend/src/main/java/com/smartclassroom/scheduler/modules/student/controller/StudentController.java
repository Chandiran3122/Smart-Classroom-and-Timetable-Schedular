package com.smartclassroom.scheduler.modules.student.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.student.dto.*;
import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import com.smartclassroom.scheduler.modules.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@Tag(name = "Student Management", description = "Endpoints for student admissions, profiles, section/batch allocations, and scheduling matrix preparation")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Admit a new student")
    public ResponseEntity<ApiResponse<StudentResponse>> createStudent(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody StudentCreateRequest request) {
        StudentResponse response = studentService.createStudent(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Student admitted successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update student profile details")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody StudentUpdateRequest request) {
        StudentResponse response = studentService.updateStudent(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Student profile updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a student profile")
    public ResponseEntity<ApiResponse<Void>> softDeleteStudent(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        studentService.softDeleteStudent(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Student soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted student profile")
    public ResponseEntity<ApiResponse<StudentResponse>> restoreStudent(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        StudentResponse response = studentService.restoreStudent(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Student profile restored successfully", null));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update student academic status")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudentStatus(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestParam StudentStatus status) {
        StudentResponse response = studentService.updateStudentStatus(id, userDetails.getId(), status);
        return ResponseEntity.ok(ApiResponse.success(response, "Student status updated successfully", null));
    }

    @PutMapping("/{id}/section")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Allocate section to student (capacity checked)")
    public ResponseEntity<ApiResponse<StudentResponse>> allocateSection(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody SectionAllocationRequest request) {
        StudentResponse response = studentService.allocateSection(id, userDetails.getId(), request.getSectionId());
        return ResponseEntity.ok(ApiResponse.success(response, "Section allocated to student", null));
    }

    @PutMapping("/{id}/batch")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Allocate batch to student")
    public ResponseEntity<ApiResponse<StudentResponse>> allocateBatch(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody BatchAllocationRequest request) {
        StudentResponse response = studentService.allocateBatch(id, userDetails.getId(), request.getBatchId());
        return ResponseEntity.ok(ApiResponse.success(response, "Batch allocated to student", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student profile by ID")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentById(@PathVariable String id) {
        StudentResponse response = studentService.getStudentById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Student profile retrieved", null));
    }

    @GetMapping("/registration/{regNumber}")
    @Operation(summary = "Get student by university registration number")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentByRegNumber(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String regNumber) {
        StudentResponse response = studentService.getStudentByRegNumber(userDetails.getTenantId(), regNumber);
        return ResponseEntity.ok(ApiResponse.success(response, "Student profile retrieved", null));
    }

    @GetMapping("/roll/{rollNumber}")
    @Operation(summary = "Get student by roll number")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentByRollNumber(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String rollNumber) {
        StudentResponse response = studentService.getStudentByRollNumber(userDetails.getTenantId(), rollNumber);
        return ResponseEntity.ok(ApiResponse.success(response, "Student profile retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all active student profiles")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAllStudents(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<StudentResponse> response = studentService.getAllStudents(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "All student profiles retrieved", null));
    }

    @GetMapping("/section/{sectionId}")
    @Operation(summary = "Get students by section ID")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getStudentsBySection(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String sectionId) {
        List<StudentResponse> response = studentService.getStudentsBySection(userDetails.getTenantId(), sectionId);
        return ResponseEntity.ok(ApiResponse.success(response, "Students by section retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter students with pagination")
    public ResponseEntity<ApiResponse<Page<StudentResponse>>> searchStudents(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody StudentSearchRequest request) {
        Page<StudentResponse> response = studentService.searchStudents(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Student search results retrieved", null));
    }

    @GetMapping("/{id}/ai-timetable-profile")
    @Operation(summary = "Get reusable AI Student Timetable Profile")
    public ResponseEntity<ApiResponse<StudentTimetableProfile>> getStudentTimetableProfile(@PathVariable String id) {
        StudentTimetableProfile profile = studentService.getStudentTimetableProfile(id);
        return ResponseEntity.ok(ApiResponse.success(profile, "Student timetable profile retrieved", null));
    }

    @GetMapping("/{id}/ai-constraint-model")
    @Operation(summary = "Get reusable AI Student Constraint Model")
    public ResponseEntity<ApiResponse<StudentConstraintModel>> getStudentConstraintModel(@PathVariable String id) {
        StudentConstraintModel model = studentService.getStudentConstraintModel(id);
        return ResponseEntity.ok(ApiResponse.success(model, "Student constraint model retrieved", null));
    }
}
