package com.gd.logsystem.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gd.logsystem.validation.ValidActivityType;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.UUID;

import java.io.Serializable;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ActivityDto implements Serializable {

    @UUID
    @NotBlank
    private String userId;

    @UUID
    private String activityId;

    @NotBlank
    @ValidActivityType
    private String type;
    private Instant activityTime;
}
