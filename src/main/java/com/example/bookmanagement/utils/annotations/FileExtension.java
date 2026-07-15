package com.example.bookmanagement.utils.annotations;

import com.example.bookmanagement.utils.validators.FileExtensionValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FileExtensionValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface FileExtension {
    String message();
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String [] allowedExtensions();
}
