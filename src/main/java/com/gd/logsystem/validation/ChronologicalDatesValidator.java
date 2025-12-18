package com.gd.logsystem.validation;

import com.gd.logsystem.dto.ActivityTimeRange;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ChronologicalDatesValidator implements ConstraintValidator<ChronologicalDates, ActivityTimeRange> {

    @Override
    public boolean isValid(ActivityTimeRange value, ConstraintValidatorContext context) {
        if (value == null) return true;
        if (value.getFrom() == null || value.getTo() == null) return true;
        return !value.getFrom().isAfter(value.getTo());
    }
}
