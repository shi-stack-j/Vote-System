package com.VM.Voting.Validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = SessionValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidSession {
    String message() default "Invalid session format or year sequence (e.g., 2020-21)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

