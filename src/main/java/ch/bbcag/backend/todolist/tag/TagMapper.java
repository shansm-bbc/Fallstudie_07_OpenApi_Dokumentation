package ch.bbcag.backend.todolist.tag;

import ch.bbcag.backend.todolist.item.Item;

import java.util.List;

public class TagMapper {

    public static TagResponseDTO toResponseDTO(Tag tag) {
        List<Long> itemIds = null;

        if (tag.getLinkedItems() != null) {
            itemIds = tag.getLinkedItems().stream().map(Item::getId).toList();
        }

        return new TagResponseDTO(tag.getId(), tag.getName(), itemIds);
    }

    public static Tag fromRequestDTO(TagRequestDTO tagRequestDTO) {
        Tag tag = new Tag();

        tag.setName(tagRequestDTO.name());

        return tag;
    }
}
