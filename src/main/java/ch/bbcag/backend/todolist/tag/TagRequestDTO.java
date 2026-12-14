package ch.bbcag.backend.todolist.tag;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TagRequestDTO(

        @NotBlank(message = "name must not be empty")
        @Size(max = 100, message = "name must not be longer than 100")
        String name
) {}
