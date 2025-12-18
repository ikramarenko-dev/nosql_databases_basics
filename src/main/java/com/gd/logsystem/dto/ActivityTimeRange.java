package com.gd.logsystem.dto;

import com.gd.logsystem.validation.ChronologicalDates;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.Instant;

@ChronologicalDates
@Getter
@Setter
public class ActivityTimeRange {

    @NotNull(message = "'from' parameter must not be null")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private Instant from;

    @NotNull(message = "'to' parameter must not be null")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private Instant to;
}
