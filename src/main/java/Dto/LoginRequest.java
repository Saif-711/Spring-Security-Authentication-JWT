package Dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotNull(message = "email is required")
        @Size(min = 2, max = 255, message = "email must be between 2 and 255 characters")
        String email,

        @NotNull(message = "password is required")
        @Size(min = 2, max = 50, message = "min is 2 characters and max is 50 characters")
        String password
) {
}
