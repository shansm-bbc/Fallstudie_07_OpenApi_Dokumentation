package ch.bbcag.backend.todolist.person;

import java.util.List;

public record PersonResponseDTO(
        Long id,
        String username,
        List<Long> itemIds
) {}
