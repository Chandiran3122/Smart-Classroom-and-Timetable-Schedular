package com.smartclassroom.scheduler.modules.masterdata.controller;

import com.smartclassroom.scheduler.modules.masterdata.entity.*;
import com.smartclassroom.scheduler.modules.masterdata.service.MasterDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/masterdata")
@RequiredArgsConstructor
@Tag(name = "Master Data Management (MDM)", description = "Endpoints for managing departments, rooms, courses, and subjects")
public class MasterDataController {

    private final MasterDataService masterDataService;

    // Department Endpoints
    @GetMapping("/departments")
    @Operation(summary = "List all departments for a given tenant")
    public ResponseEntity<List<DepartmentEntity>> getDepartments(@RequestParam String tenantId) {
        return ResponseEntity.ok(masterDataService.getDepartmentsByTenant(tenantId));
    }

    @PostMapping("/departments")
    @Operation(summary = "Create a new department")
    public ResponseEntity<DepartmentEntity> createDepartment(@RequestBody DepartmentEntity department) {
        return ResponseEntity.status(HttpStatus.CREATED).body(masterDataService.createDepartment(department));
    }

    // Room Endpoints
    @GetMapping("/rooms")
    @Operation(summary = "List all classroom and lab rooms")
    public ResponseEntity<List<RoomEntity>> getRooms() {
        return ResponseEntity.ok(masterDataService.getAllRooms());
    }

    @PostMapping("/rooms")
    @Operation(summary = "Create a new room or laboratory")
    public ResponseEntity<RoomEntity> createRoom(@RequestBody RoomEntity room) {
        return ResponseEntity.status(HttpStatus.CREATED).body(masterDataService.createRoom(room));
    }

    // Course Endpoints
    @GetMapping("/courses")
    @Operation(summary = "List courses for a department")
    public ResponseEntity<List<CourseEntity>> getCourses(@RequestParam String departmentId) {
        return ResponseEntity.ok(masterDataService.getCoursesByDepartment(departmentId));
    }

    @PostMapping("/courses")
    @Operation(summary = "Create a new academic course")
    public ResponseEntity<CourseEntity> createCourse(@RequestBody CourseEntity course) {
        return ResponseEntity.status(HttpStatus.CREATED).body(masterDataService.createCourse(course));
    }

    // Subject Endpoints
    @GetMapping("/subjects")
    @Operation(summary = "List subjects for a course")
    public ResponseEntity<List<SubjectEntity>> getSubjects(@RequestParam String courseId) {
        return ResponseEntity.ok(masterDataService.getSubjectsByCourse(courseId));
    }

    @PostMapping("/subjects")
    @Operation(summary = "Create a new subject with lecture/lab hours")
    public ResponseEntity<SubjectEntity> createSubject(@RequestBody SubjectEntity subject) {
        return ResponseEntity.status(HttpStatus.CREATED).body(masterDataService.createSubject(subject));
    }
}
