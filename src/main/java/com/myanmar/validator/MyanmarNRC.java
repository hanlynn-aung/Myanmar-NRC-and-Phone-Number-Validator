package com.myanmar.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MyanmarNRCValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface MyanmarNRC {
    String message() default "Invalid Myanmar NRC format";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
