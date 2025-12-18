package com.gd.logsystem.controller;

import com.gd.logsystem.dto.*;
import com.gd.logsystem.service.ActivityService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.UUID;


@Slf4j
@Validated
@RestController
@RequestMapping("/v1/activities")
public class ActivityController {

    private final ActivityService service;

    public ActivityController(ActivityService service) {
        this.service = service;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ActivityDto> createActivity(@Valid @RequestBody ActivityDto activity) {
        ActivityDto dto = service.save(activity);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping(path = "/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ActivitiesResponse> getActivitiesByUser(@PathVariable UUID userId) {
        ActivitiesResponse response = new ActivitiesResponse();
        response.setActivities(service.findAllByUserId(userId.toString()));
        return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/{userId}/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ErrorResponse> getActivitiesByUserAndTime(
            @PathVariable String userId,
            @ModelAttribute @Valid ActivityTimeRange range) {

        ActivitiesResponse response = new ActivitiesResponse();
        response.setActivities(service.findAllByUserIdAndActivityTimeBetween(userId, range.getFrom(), range.getTo()));
        return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/{userId}/recent", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ActivitiesResponse> getRecentActivities(
            @PathVariable String userId,

            @RequestParam(defaultValue = "5")
            @Positive(message = "limit must be greater than 0")
            int limit) {

        ActivitiesResponse response = new ActivitiesResponse();
        response.setActivities(service.findRecentByUserId(userId, limit));
        return ResponseEntity.ok(response);
    }
}