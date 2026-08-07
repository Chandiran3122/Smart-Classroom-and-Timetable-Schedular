package com.smartclassroom.scheduler.modules.timetable.mapper;

import com.smartclassroom.scheduler.modules.timetable.dto.TimetableResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TimetableMapper {

    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    TimetableResponse toDto(TimetableEntity entity);

    List<TimetableResponse> toDtoList(List<TimetableEntity> entities);
}
