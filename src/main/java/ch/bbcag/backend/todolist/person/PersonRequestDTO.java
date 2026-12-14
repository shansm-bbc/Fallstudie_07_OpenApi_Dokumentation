package ch.bbcag.backend.todolist.person;

import jakarta.validation.constraints.NotBlank;

public record PersonRequestDTO(
        @NotBlank(message = "must not be blank")
        String username
) {}
