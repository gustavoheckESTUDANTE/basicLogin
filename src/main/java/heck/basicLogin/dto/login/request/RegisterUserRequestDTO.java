package heck.basicLogin.dto.login.request;

import jakarta.validation.constraints.NotEmpty;

public record RegisterUserRequestDTO(

        @NotEmpty(message = "The name is a required camp")
        String name,

        @NotEmpty(message = "The email is required camp")
        String email,

        @NotEmpty(message = "The password is required camp")
        String password
) {
}
