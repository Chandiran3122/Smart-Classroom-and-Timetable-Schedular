package com.smartclassroom.scheduler.modules.attendance.mapper;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AttendanceMapper {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;
    private final RoomRepository roomRepository;

    public AttendanceMapper(StudentRepository studentRepository,
                            FacultyRepository facultyRepository,
                            SubjectRepository subjectRepository,
                            RoomRepository roomRepository) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
        this.roomRepository = roomRepository;
    }

    public AttendanceResponse toDto(AttendanceEntity entity) {
        if (entity == null) return null;

        String studentName = null;
        if (entity.getStudentId() != null) {
            studentName = studentRepository.findById(entity.getStudentId())
                    .map(StudentEntity::getFullName).orElse("Unknown Student");
        }

        String facultyName = null;
        if (entity.getFacultyId() != null) {
            facultyName = facultyRepository.findById(entity.getFacultyId())
                    .map(FacultyEntity::getFullName).orElse("Unknown Faculty");
        }

        String subjectCode = subjectRepository.findById(entity.getSubjectId())
                .map(SubjectEntity::getCode).orElse("Unknown");

        String roomCode = roomRepository.findById(entity.getRoomId())
                .map(RoomEntity::getRoomCode).orElse("Unknown");

        return AttendanceResponse.builder()
                .id(entity.getId())
                .tenantId(entity.getTenantId())
                .academicYearId(entity.getAcademicYearId())
                .semesterId(entity.getSemesterId())
                .departmentId(entity.getDepartmentId())
                .programId(entity.getProgramId())
                .sectionId(entity.getSectionId())
                .batchId(entity.getBatchId())
                .studentId(entity.getStudentId())
                .studentName(studentName)
                .facultyId(entity.getFacultyId())
                .facultyName(facultyName)
                .subjectId(entity.getSubjectId())
                .subjectCode(subjectCode)
                .roomId(entity.getRoomId())
                .roomCode(roomCode)
                .timetableEntryId(entity.getTimetableEntryId())
                .attendanceType(entity.getAttendanceType())
                .attendanceStatus(entity.getAttendanceStatus())
                .markedBy(entity.getMarkedBy())
                .markedTime(entity.getMarkedTime())
                .attendanceSource(entity.getAttendanceSource())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public List<AttendanceResponse> toDtoList(List<AttendanceEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
