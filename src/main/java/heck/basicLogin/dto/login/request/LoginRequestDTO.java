package heck.basicLogin.dto.login.request;

import jakarta.validation.constraints.NotEmpty;

public record LoginRequestDTO (
        @NotEmpty(message = "The email is required camp")
        String email,

        @NotEmpty(message = "The password is required camp")
        String password
) {}
