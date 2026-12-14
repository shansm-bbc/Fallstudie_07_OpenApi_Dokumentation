package ch.bbcag.backend.todolist.item;

import java.time.LocalDateTime;
import java.util.List;

public record ItemResponseDTO(
        Long id,
        String name,
        String description,
        Long personId,
        Boolean done,
        LocalDateTime createdAt,
        List<Long> tagIds
) {}
