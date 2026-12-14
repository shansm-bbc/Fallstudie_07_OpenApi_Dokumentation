package ch.bbcag.backend.todolist.security;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequestDTO(
        @NotBlank(message = "username must not be empty")
        @Size(max = 45, message = "username length must be not more than 45")
        String username,

        @NotBlank(message = "password must not be empty")
        @Size(min = 8, max = 255, message = "password length must be between 8 and 255")
        String password
) {}
