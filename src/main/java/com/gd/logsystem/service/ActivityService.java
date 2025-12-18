package com.gd.logsystem.service;

import com.gd.logsystem.dto.ActivityDto;
import com.gd.logsystem.mapper.ActivityMapper;
import com.gd.logsystem.model.Activity;
import com.gd.logsystem.repository.ActivityRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@AllArgsConstructor
public class ActivityService {

    private final ActivityRepository repository;

    public ActivityDto save(ActivityDto activityDto) {
        Activity entity = repository.save(ActivityMapper.toEntity(activityDto));
        return ActivityMapper.toDto(entity);
    }

    public List<ActivityDto> findAllByUserId(String userId) {
        return ActivityMapper.toDtoList(repository.findByUserId(userId));
    }

    public List<ActivityDto> findAllByUserIdAndActivityTimeBetween(String userId, Instant from, Instant to) {
        return ActivityMapper.toDtoList(
                repository.findByUserIdAndActivityTimeBetween(userId, from, to)
        );
    }

    public List<ActivityDto> findRecentByUserId(String userId, int limit) {
        List<Activity> entities = repository.findRecentByUserIdWithLimit(userId, limit);
        return ActivityMapper.toDtoList(entities);
    }
}
