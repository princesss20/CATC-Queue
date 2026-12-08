package auth_validation;

import jakarta.validation.constraints.*;

@ValidStudentId
public record LoginStudentRequest(
    @NotBlank(message = "Student ID is required") String studentId,
    @NotNull(message = "Please select a course") Course course,
    @NotBlank(message = "Password is required") String password
) implements StudentIdCarrier {}
