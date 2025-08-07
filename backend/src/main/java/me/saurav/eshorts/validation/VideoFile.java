package me.saurav.eshorts.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import me.saurav.eshorts.validation.validator.VideoFileValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Constraint(validatedBy = VideoFileValidator.class)
@Target({ FIELD, PARAMETER })
@Retention(RUNTIME)
public @interface VideoFile {
    String message() default "Invalid file: must be a video of size <= 10MB";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}