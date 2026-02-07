package com.myanmar.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MyanmarPhoneNumberValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface MyanmarPhoneNumber {
    String message() default "Invalid Myanmar phone number";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
