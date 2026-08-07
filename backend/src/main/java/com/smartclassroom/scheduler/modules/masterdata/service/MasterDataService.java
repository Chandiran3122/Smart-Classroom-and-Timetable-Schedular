package com.smartclassroom.scheduler.modules.masterdata.service;

import com.smartclassroom.scheduler.modules.masterdata.entity.*;
import com.smartclassroom.scheduler.modules.masterdata.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterDataService {

    private final DepartmentRepository departmentRepository;
    private final RoomRepository roomRepository;
    private final CourseRepository courseRepository;
    private final SubjectRepository subjectRepository;

    // Departments
    @Transactional(readOnly = true)
    public List<DepartmentEntity> getDepartmentsByTenant(String tenantId) {
        return departmentRepository.findByTenantId(tenantId);
    }

    @Transactional
    public DepartmentEntity createDepartment(DepartmentEntity department) {
        return departmentRepository.save(department);
    }

    // Rooms
    @Transactional(readOnly = true)
    public List<RoomEntity> getAllRooms() {
        return roomRepository.findAll();
    }

    @Transactional
    public RoomEntity createRoom(RoomEntity room) {
        return roomRepository.save(room);
    }

    // Courses
    @Transactional(readOnly = true)
    public List<CourseEntity> getCoursesByDepartment(String departmentId) {
        return courseRepository.findByDepartmentId(departmentId);
    }

    @Transactional
    public CourseEntity createCourse(CourseEntity course) {
        return courseRepository.save(course);
    }

    // Subjects
    @Transactional(readOnly = true)
    public List<SubjectEntity> getSubjectsByCourse(String courseId) {
        return subjectRepository.findByCourseId(courseId);
    }

    @Transactional
    public SubjectEntity createSubject(SubjectEntity subject) {
        return subjectRepository.save(subject);
    }
}
