package com.gd.logsystem.validation;

import com.gd.logsystem.dto.ActivityType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ActivityTypeValidator implements ConstraintValidator<ValidActivityType, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return ActivityType.isValidType(value);
    }
}
