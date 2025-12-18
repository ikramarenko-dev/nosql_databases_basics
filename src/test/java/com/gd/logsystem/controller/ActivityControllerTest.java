package com.gd.logsystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gd.logsystem.dto.ActivityDto;
import com.gd.logsystem.service.ActivityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ActivityController.class)
class ActivityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ActivityService activityService;

    @Autowired
    private ObjectMapper objectMapper;

    private ActivityDto testActivityDto;
    private String testUserIdStr;
    private UUID testUserIdUuid;

    @BeforeEach
    void setUp() {
        testUserIdUuid = UUID.randomUUID();
        testUserIdStr = testUserIdUuid.toString();

        testActivityDto = new ActivityDto(); // Assuming ActivityDto exists
        testActivityDto.setUserId(testUserIdStr);
        testActivityDto.setType("LOGIN");
        testActivityDto.setActivityTime(Instant.now());
    }

    @Test
    void createActivity_ShouldReturnCreated_WhenDtoIsValid() throws Exception {
        when(activityService.save(any(ActivityDto.class))).thenReturn(testActivityDto);

        mockMvc.perform(post("/v1/activities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testActivityDto))) // Serialize DTO to JSON
                .andExpect(status().isCreated()) // 201
                .andExpect(jsonPath("$.userId", is(testUserIdStr)))
                .andExpect(jsonPath("$.type", is("LOGIN")));

        verify(activityService).save(any(ActivityDto.class));
    }

    @Test
    void createActivity_ShouldReturnBadRequest_WhenDtoIsInvalid() throws Exception {
        ActivityDto invalidDto = new ActivityDto(); // e.g., missing a @NotNull field
        invalidDto.setUserId(testUserIdStr);

        mockMvc.perform(post("/v1/activities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest()); // 400

        verify(activityService, never()).save(any());
    }

    @Test
    void getActivitiesByUser_ShouldReturnOkAndActivities() throws Exception {
        List<ActivityDto> activities = Collections.singletonList(testActivityDto);
        when(activityService.findAllByUserId(testUserIdStr)).thenReturn(activities);

        mockMvc.perform(get("/v1/activities/{userId}", testUserIdUuid) // Use the UUID here
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) // 200
                .andExpect(jsonPath("$.activities", hasSize(1)))
                .andExpect(jsonPath("$.activities[0].userId", is(testUserIdStr)));

        verify(activityService).findAllByUserId(testUserIdStr);
    }

    @Test
    void getActivitiesByUserAndTime_ShouldReturnOkAndActivities() throws Exception {
        Instant from = Instant.parse("2025-01-01T10:00:00Z");
        Instant to = Instant.parse("2025-01-01T12:00:00Z");
        List<ActivityDto> activities = Collections.singletonList(testActivityDto);

        when(activityService.findAllByUserIdAndActivityTimeBetween(testUserIdStr, from, to))
                .thenReturn(activities);

        mockMvc.perform(get("/v1/activities/{userId}/all", testUserIdStr)
                        .param("from", from.toString())
                        .param("to", to.toString())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activities", hasSize(1)));

        verify(activityService).findAllByUserIdAndActivityTimeBetween(testUserIdStr, from, to);
    }

    @Test
    void getActivitiesByUserAndTime_ShouldReturnBadRequest_WhenFromIsAfterTo() throws Exception {
        Instant from = Instant.parse("2025-01-01T12:00:00Z"); // 'from' is later
        Instant to = Instant.parse("2025-01-01T10:00:00Z");   // 'to' is earlier

        mockMvc.perform(get("/v1/activities/{userId}/all", testUserIdStr)
                        .param("from", from.toString())
                        .param("to", to.toString())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()) // 400
                .andExpect(jsonPath("$.message", is("'from' timestamp must be before or equal to 'to' timestamp.")));

        verify(activityService, never()).findAllByUserIdAndActivityTimeBetween(any(), any(), any());
    }

    @Test
    void getActivitiesByUserAndTime_ShouldReturnBadRequest_WhenParamsAreMissing() throws Exception {
        mockMvc.perform(get("/v1/activities/{userId}/all", testUserIdStr)
                        .param("to", Instant.now().toString())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()); // 400 (due to @NotNull)

        mockMvc.perform(get("/v1/activities/{userId}/all", testUserIdStr)
                        .param("from", Instant.now().toString())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()); // 400 (due to @NotNull)

        verify(activityService, never()).findAllByUserIdAndActivityTimeBetween(any(), any(), any());
    }

    @Test
    void getRecentActivities_ShouldUseDefaultLimitOf5() throws Exception {
        int defaultLimit = 5;
        List<ActivityDto> activities = Collections.nCopies(defaultLimit, testActivityDto);
        when(activityService.findRecentByUserId(testUserIdStr, defaultLimit)).thenReturn(activities);

        mockMvc.perform(get("/v1/activities/{userId}/recent", testUserIdStr)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activities", hasSize(defaultLimit)));

        verify(activityService).findRecentByUserId(testUserIdStr, defaultLimit);
    }

    @Test
    void getRecentActivities_ShouldUseProvidedLimit() throws Exception {
        int limit = 3;
        List<ActivityDto> activities = Collections.nCopies(limit, testActivityDto);
        when(activityService.findRecentByUserId(testUserIdStr, limit)).thenReturn(activities);

        mockMvc.perform(get("/v1/activities/{userId}/recent", testUserIdStr)
                        .param("limit", String.valueOf(limit))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activities", hasSize(limit)));

        verify(activityService).findRecentByUserId(testUserIdStr, limit);
    }

    @Test
    void getRecentActivities_ShouldReturnBadRequest_WhenLimitIsNotPositive() throws Exception {
        int limit = 0; // Not positive

        mockMvc.perform(get("/v1/activities/{userId}/recent", testUserIdStr)
                        .param("limit", String.valueOf(limit))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()); // 400 (due to @Positive)

        verify(activityService, never()).findRecentByUserId(any(), anyInt());
    }
}