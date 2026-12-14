package ch.bbcag.backend.todolist.person;

import ch.bbcag.backend.todolist.item.Item;

import java.util.ArrayList;
import java.util.List;

public class PersonMapper {
    public static PersonResponseDTO toResponseDTO(Person person) {
        List<Long> itemIds = new ArrayList<>();

        if (person.getItems() != null) {
            itemIds.addAll(person
                    .getItems()
                    .stream()
                    .map(Item::getId)
                    .toList()
            );
        }

        return new PersonResponseDTO(person.getId(), person.getUsername(), itemIds);
    }

    public static Person fromRequestDTO(PersonRequestDTO personRequestDTO) {
        Person person = new Person();
        person.setUsername(personRequestDTO.username());
        return person;
    }

}
