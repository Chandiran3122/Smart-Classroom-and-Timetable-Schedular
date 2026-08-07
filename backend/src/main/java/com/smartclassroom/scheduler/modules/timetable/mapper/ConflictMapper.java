package com.smartclassroom.scheduler.modules.timetable.mapper;

import com.smartclassroom.scheduler.modules.timetable.dto.ConflictResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableConflictEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ConflictMapper {

    @Mapping(target = "detectedAt", source = "createdAt")
    @Mapping(target = "entityIds", ignore = true)
    ConflictResponse toDto(TimetableConflictEntity entity);

    List<ConflictResponse> toDtoList(List<TimetableConflictEntity> entities);
}
