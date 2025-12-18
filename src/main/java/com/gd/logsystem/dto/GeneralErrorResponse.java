package com.gd.logsystem.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GeneralErrorResponse extends ErrorResponse implements Serializable {

    public GeneralErrorResponse(String message) {
        super(message);
    }
}
