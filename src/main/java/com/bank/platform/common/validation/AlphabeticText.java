package com.bank.platform.common.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.ReportAsSingleViolation;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {})
@Pattern(regexp = "^[\\p{L} .'-]+$")
@ReportAsSingleViolation
public @interface AlphabeticText {
    String message() default "{validation.alphabeticText}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}