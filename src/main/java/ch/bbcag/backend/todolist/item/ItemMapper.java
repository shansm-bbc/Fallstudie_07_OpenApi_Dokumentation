package ch.bbcag.backend.todolist.item;

import ch.bbcag.backend.todolist.person.Person;
import ch.bbcag.backend.todolist.tag.Tag;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ItemMapper {


    public static ItemResponseDTO toResponseDTO(Item item) {
        Long personId = null;

        if (item.getPerson() != null) {
            personId = item.getPerson().getId();
        }

        List<Long> tagIds = new ArrayList<>();

        if (item.getLinkedTags() != null) {
            for (Tag tag : item.getLinkedTags()) {
                tagIds.add(tag.getId());
            }
        }

        return new ItemResponseDTO(
                item.getId(),
                item.getName(),
                item.getDescription(),
                personId,
                item.getDone(),
                item.getCreatedAt(),
                tagIds
        );
    }


    public static Item fromRequestDTO(ItemRequestDTO itemRequestDTO) {
        Item item = new Item();

        item.setName(itemRequestDTO.name());
        item.setDescription(itemRequestDTO.description());
        item.setDone(itemRequestDTO.done());

        if (itemRequestDTO.personId() != null) {
            item.setPerson(new Person(itemRequestDTO.personId()));
        }

        if (itemRequestDTO.tagIds() != null) {
            Set<Tag> linkedTags = itemRequestDTO
                    .tagIds()
                    .stream()
                    .map(ItemMapper::createNewTagWithId)
                    .collect(Collectors.toSet());

            item.setLinkedTags(linkedTags);
        }

        return item;
    }

    private static Tag createNewTagWithId(Long id) {
        Tag tag = new Tag();
        tag.setId(id);
        return tag;
    }
}
