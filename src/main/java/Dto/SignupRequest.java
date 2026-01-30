package Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequest(
        @NotBlank(message = "email is required")
        @Email(message = "email must be valid")
        @Size(max = 255)
        String email,

        @NotBlank(message = "password is required")
        @Size(min = 6, max = 100, message = "password must be between 6 and 100 characters")
        String password,

        @NotBlank(message = "firstName is required")
        @Size(min = 1, max = 100)
        String firstName,

        @NotBlank(message = "lastName is required")
        @Size(min = 1, max = 100)
        String lastName
) {
}
