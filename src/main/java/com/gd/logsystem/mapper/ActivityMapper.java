package com.gd.logsystem.mapper;

import com.gd.logsystem.dto.ActivityDto;
import com.gd.logsystem.dto.ActivityType;
import com.gd.logsystem.model.Activity;

import java.time.Instant;
import java.util.List;


public abstract class ActivityMapper {

    public static Activity toEntity(ActivityDto dto) {
        Activity activity = new Activity();
        activity.setUserId(dto.getUserId());
        activity.setActivityId(ActivityType.getUuidByActivityType(dto.getType()));
        activity.setActivityType(dto.getType());
        activity.setActivityTime(dto.getActivityTime() != null
                ? dto.getActivityTime()
                : Instant.now());
        return activity;
    }

    public static ActivityDto toDto(Activity entity) {
        ActivityDto dto = new ActivityDto();
        dto.setUserId(entity.getUserId());
        dto.setActivityId(entity.getActivityId());
        dto.setType(entity.getActivityType());
        dto.setActivityTime(entity.getActivityTime());
        return dto;
    }

    public static List<ActivityDto> toDtoList(List<Activity> entities) {
        return entities.stream()
                .map(ActivityMapper::toDto)
                .peek(dto -> dto.setUserId(null))
                .peek(dto -> dto.setActivityId(null))
                .toList();
    }
}
