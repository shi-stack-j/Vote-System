package com.VM.Voting.Validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SessionValidator implements ConstraintValidator<ValidSession, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false; // null is not valid
        }

        // Check format: YYYY-YY (where YYYY starts with 19 or 20)
        if (!value.matches("^(19|20)\\d{2}-\\d{2}$")) {
            return false;
        }

        try {
            int startYear = Integer.parseInt(value.substring(0, 4));
            int endYearLast2 = Integer.parseInt(value.substring(5));

            // Ensure years are consecutive (last 2 digits match startYear+1)
            int expectedEndYearLast2 = (startYear + 1) % 100;

            return endYearLast2 == expectedEndYearLast2;

        } catch (NumberFormatException e) {
            return false;
        }
    }
}
