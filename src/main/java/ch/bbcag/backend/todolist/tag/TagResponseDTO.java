package ch.bbcag.backend.todolist.tag;

import java.util.List;

public record TagResponseDTO(
        Long id,
        String name,
        List<Long> itemIds
) {}
