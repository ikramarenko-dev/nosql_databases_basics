package com.gd.logsystem.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ChronologicalDatesValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ChronologicalDates {

    String message() default "'from' timestamp must be before or equal to 'to' timestamp.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

