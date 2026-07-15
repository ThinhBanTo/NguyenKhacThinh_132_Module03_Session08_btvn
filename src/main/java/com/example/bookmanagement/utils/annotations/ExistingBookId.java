package com.example.bookmanagement.utils.annotations;

import com.example.bookmanagement.utils.validators.BookIdValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = BookIdValidator.class)
@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExistingBookId {
    String message() default "Book Id is invalid";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
