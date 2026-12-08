package auth_validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StudentIdValidator implements ConstraintValidator<ValidStudentId, StudentIdCarrier> {
    @Override
    public boolean isValid(StudentIdCarrier req, ConstraintValidatorContext context) {
        if (req == null || req.course() == null || req.studentId() == null) return true;
        String prefix = req.course().getPrefix();
        String studentId = req.studentId().trim().toUpperCase();
        String pattern = "^" + prefix + "\\d{2}-?\\d{3,4}$";
        if (!studentId.matches(pattern)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Invalid Student ID for " + req.course() + ". Dapat nagsisimula sa " + prefix + " tulad ng " + prefix + "21-1234").addPropertyNode("studentId").addConstraintViolation();
            return false;
        }
        return true;
    }
}
