package com.smartclassroom.scheduler.modules.timetable.service;

import com.smartclassroom.scheduler.modules.timetable.dto.*;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import com.smartclassroom.scheduler.modules.timetable.model.*;

import java.util.List;

public interface TimetableService {

    TimetableResponse createTimetable(String tenantId, String currentUserId, TimetableCreateRequest request);

    TimetableResponse getTimetableById(String id);

    List<TimetableResponse> getTimetablesBySemester(String tenantId, String semesterId);

    List<TimetableResponse> getTimetablesBySection(String tenantId, String sectionId);

    List<TimetableResponse> searchTimetables(String tenantId, TimetableSearchRequest request);

    TimetableResponse publishTimetable(String id, String currentUserId);

    TimetableResponse archiveTimetable(String id, String currentUserId);

    TimetableResponse rollbackTimetable(String id, String currentUserId);

    void softDeleteTimetable(String id, String currentUserId);

    TimetableResponse lockTimetable(String id, String currentUserId);

    TimetableResponse unlockTimetable(String id, String currentUserId);

    List<TimetableEntryResponse> getTimetableEntries(String timetableId);

    FacultyScheduleModel getFacultySchedule(String timetableId, String facultyId);

    SectionScheduleModel getSectionSchedule(String timetableId, String sectionId);

    RoomScheduleModel getRoomSchedule(String timetableId, String roomId);
}
