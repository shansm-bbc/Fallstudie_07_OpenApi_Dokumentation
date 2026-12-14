package ch.bbcag.backend.todolist.person;

import ch.bbcag.backend.todolist.commons.BaseEntity;
import ch.bbcag.backend.todolist.item.Item;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Person extends BaseEntity {

    @Column(unique = true)
    private String username;

    private String password;

    @OneToMany(mappedBy = "person")
    private Set<Item> items;


    public Person(Long id) {
        super(id);
    }

    public Person() {
    }


    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Item> getItems() {
        return items;
    }

    public void setItems(Set<Item> items) {
        this.items = items;
    }
}
