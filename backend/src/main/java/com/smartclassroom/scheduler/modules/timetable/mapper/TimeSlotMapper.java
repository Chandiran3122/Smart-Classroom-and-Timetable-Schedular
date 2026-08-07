package com.smartclassroom.scheduler.modules.timetable.mapper;

import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TimeSlotMapper {

    TimeSlotResponse toDto(TimeSlotEntity entity);

    List<TimeSlotResponse> toDtoList(List<TimeSlotEntity> entities);
}
