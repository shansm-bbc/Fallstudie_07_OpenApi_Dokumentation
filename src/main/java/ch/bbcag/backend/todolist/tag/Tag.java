package ch.bbcag.backend.todolist.tag;

import ch.bbcag.backend.todolist.commons.BaseEntity;
import ch.bbcag.backend.todolist.item.Item;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

import java.util.Set;

@Entity
public class Tag extends BaseEntity {

    private String name;

    @ManyToMany(mappedBy = "linkedTags")
    private Set<Item> linkedItems;


    public Tag(Long id) {
        super(id);
    }

    public Tag() {
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Item> getLinkedItems() {
        return linkedItems;
    }

    public void setLinkedItems(Set<Item> linkedItems) {
        this.linkedItems = linkedItems;
    }
}
