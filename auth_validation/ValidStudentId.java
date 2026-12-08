package auth_validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.TYPE}) @Retention(RetentionPolicy.RUNTIME) @Constraint(validatedBy = StudentIdValidator.class) @Documented
public @interface ValidStudentId {
    String message() default "Student ID does not match the selected course";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
         }
