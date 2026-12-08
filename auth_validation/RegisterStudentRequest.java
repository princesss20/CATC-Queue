package auth_validation;

import jakarta.validation.constraints.*;

@ValidStudentId
public record RegisterStudentRequest(
    @NotBlank(message = "Student ID is required") String studentId,
    @NotNull(message = "Please select a course") Course course,
    @NotBlank(message = "Full name is required") String fullName,
    @NotBlank(message = "Email is required") @Email(message = "Invalid email format") @Pattern(regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$", message = "Email must be @gmail.com") String email,
    @NotBlank(message = "Password is required") @Size(min = 8, message = "Password must be at least 8 characters") String password
) implements StudentIdCarrier {}
