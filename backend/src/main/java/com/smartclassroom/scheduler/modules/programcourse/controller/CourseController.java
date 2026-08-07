package com.smartclassroom.scheduler.modules.programcourse.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.programcourse.dto.*;
import com.smartclassroom.scheduler.modules.programcourse.service.CourseService;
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
@RequestMapping("/api/v1/courses")
@Tag(name = "Course Management", description = "Enterprise APIs for managing academic courses, credit hours, and course types")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create a new course")
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody CourseCreateRequest request) {
        CourseResponse response = courseService.createCourse(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Course created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update course details")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @Valid @RequestBody CourseUpdateRequest request) {
        CourseResponse response = courseService.updateCourse(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Course updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a course")
    public ResponseEntity<ApiResponse<Void>> softDeleteCourse(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        courseService.softDeleteCourse(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Course soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted course")
    public ResponseEntity<ApiResponse<CourseResponse>> restoreCourse(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        CourseResponse response = courseService.restoreCourse(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Course restored successfully", null));
    }

    @PostMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Activate a course")
    public ResponseEntity<ApiResponse<CourseResponse>> activateCourse(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        CourseResponse response = courseService.activateCourse(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Course activated successfully", null));
    }

    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Deactivate a course")
    public ResponseEntity<ApiResponse<CourseResponse>> deactivateCourse(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        CourseResponse response = courseService.deactivateCourse(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Course deactivated successfully", null));
    }

    @PostMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Archive a course")
    public ResponseEntity<ApiResponse<CourseResponse>> archiveCourse(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        CourseResponse response = courseService.archiveCourse(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Course archived successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get course details by ID")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourseById(@PathVariable String id) {
        CourseResponse response = courseService.getCourseById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Course retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get course details by unique code")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourseByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        CourseResponse response = courseService.getCourseByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Course retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active courses in institution")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getAllCourses(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<CourseResponse> response = courseService.getAllCourses(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Courses retrieved successfully", null));
    }

    @GetMapping("/program/{programId}")
    @Operation(summary = "Get all courses by program ID")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getCoursesByProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String programId) {
        List<CourseResponse> response = courseService.getCoursesByProgram(userDetails.getTenantId(), programId);
        return ResponseEntity.ok(ApiResponse.success(response, "Courses by program retrieved", null));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get all courses by department ID")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getCoursesByDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String departmentId) {
        List<CourseResponse> response = courseService.getCoursesByDepartment(userDetails.getTenantId(), departmentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Courses by department retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter courses with pagination")
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> searchCourses(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody CourseSearchRequest request) {
        Page<CourseResponse> response = courseService.searchCourses(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Course search results retrieved", null));
    }
}
