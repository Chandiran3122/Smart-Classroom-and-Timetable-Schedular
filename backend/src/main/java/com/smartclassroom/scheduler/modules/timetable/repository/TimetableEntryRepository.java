package com.smartclassroom.scheduler.modules.timetable.repository;

import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface TimetableEntryRepository extends JpaRepository<TimetableEntryEntity, String> {

    List<TimetableEntryEntity> findByTimetableId(String timetableId);

    List<TimetableEntryEntity> findByTimetableIdAndDayOfWeek(String timetableId, DayOfWeek dayOfWeek);

    List<TimetableEntryEntity> findByTimetableIdAndFacultyId(String timetableId, String facultyId);

    List<TimetableEntryEntity> findByTimetableIdAndSectionId(String timetableId, String sectionId);

    List<TimetableEntryEntity> findByTimetableIdAndRoomId(String timetableId, String roomId);

    List<TimetableEntryEntity> findByFacultyIdAndDayOfWeekAndTimeSlotId(String facultyId, DayOfWeek dayOfWeek, String timeSlotId);

    List<TimetableEntryEntity> findByRoomIdAndDayOfWeekAndTimeSlotId(String roomId, DayOfWeek dayOfWeek, String timeSlotId);

    List<TimetableEntryEntity> findBySectionIdAndDayOfWeekAndTimeSlotId(String sectionId, DayOfWeek dayOfWeek, String timeSlotId);

    void deleteByTimetableId(String timetableId);
}
