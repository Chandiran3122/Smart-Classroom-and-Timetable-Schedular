package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.faculty.dto.*;
import com.smartclassroom.scheduler.modules.faculty.entity.ClassNoteEntity;
import com.smartclassroom.scheduler.modules.student.entity.AnnouncementEntity;
import com.smartclassroom.scheduler.modules.student.entity.LearningResourceEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Map;

@Component
public class FacultyPortalMapper {

    public AnnouncementResponse toAnnouncementResponse(AnnouncementEntity a, boolean isRead, String deptName) {
        if (a == null) return null;
        return AnnouncementResponse.builder()
                .id(a.getId())
                .title(a.getTitle())
                .content(a.getContent())
                .announcementType(a.getAnnouncementType())
                .targetDepartmentId(a.getTargetDepartmentId())
                .targetDepartmentName(deptName != null ? deptName : "Institutional")
                .isPinned(a.getIsPinned())
                .isRead(isRead)
                .createdAt(a.getCreatedAt())
                .build();
    }

    public StudentListResponse toStudentListResponse(StudentEntity s, String sectionCode, double attendancePct) {
        if (s == null) return null;
        return StudentListResponse.builder()
                .studentId(s.getId())
                .rollNumber(s.getRollNumber())
                .fullName(s.getFullName())
                .sectionCode(sectionCode != null ? sectionCode : "N/A")
                .email(s.getEmail())
                .overallAttendancePercentage(attendancePct)
                .cgpa(s.getCgpa().doubleValue())
                .academicStatus(s.getAcademicStanding() != null ? s.getAcademicStanding().name() : "GOOD_STANDING")
                .build();
    }

    public AcademicResourceResponse toResourceResponse(LearningResourceEntity r, String subjectCode, String subjectName, int downloads) {
        if (r == null) return null;
        return AcademicResourceResponse.builder()
                .id(r.getId())
                .subjectId(r.getSubjectId())
                .subjectCode(subjectCode)
                .subjectName(subjectName)
                .title(r.getTitle())
                .description(r.getDescription())
                .resourceType(r.getResourceType())
                .fileUrl(r.getFileUrl())
                .fileName(r.getFileName())
                .fileSizeBytes(r.getFileSizeBytes())
                .version(1) // Defaults to version 1
                .downloadCount(downloads)
                .createdAt(r.getCreatedAt())
                .build();
    }

    public ClassManagementResponse toClassManagementResponse(ClassNoteEntity note, String subjectCode, String subjectName, String sectionCode, String roomCode) {
        if (note == null) return null;
        return ClassManagementResponse.builder()
                .id(note.getId())
                .timetableEntryId(note.getTimetableEntryId())
                .classDate(note.getNoteDate())
                .subjectCode(subjectCode)
                .subjectName(subjectName)
                .sectionCode(sectionCode)
                .roomCode(roomCode)
                .status("COMPLETED")
                .classNotesContent(note.getContent())
                .build();
    }
}
