package ch.bbcag.backend.todolist.item;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ItemRequestDTO(

        @NotBlank(message = "name must not be empty")
        @Size(max = 45, message = "name must not be longer than 45")
        String name,

        @Size(max = 300, message = "description must not be longer than 300")
        String description,

        @NotNull(message = "owner is required")
        Long personId,
        List<Long> tagIds,
        Boolean done
) {}
