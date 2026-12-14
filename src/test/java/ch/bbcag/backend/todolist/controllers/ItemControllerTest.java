package ch.bbcag.backend.todolist.controllers;

import ch.bbcag.backend.todolist.item.Item;
import ch.bbcag.backend.todolist.item.ItemController;
import ch.bbcag.backend.todolist.item.ItemService;
import ch.bbcag.backend.todolist.person.Person;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ItemController.class)
@AutoConfigureMockMvc(addFilters = false)
public class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ItemService itemService;


    @Test
    public void checkPost_whenValidNewItem_thenIsCreated() throws Exception {

        // 1. Mockito Mocking
        Item item = new Item();
        item.setId(1L);
        item.setName("Item1");
        item.setPerson(new Person(2L));
        Mockito.when(itemService.insert(any(Item.class))).thenReturn(item);

        // 2. Ausführung des Tests mit mockMvc
        mockMvc.perform(post(ItemController.PATH)
                        .contentType("application/json")
                        .content("""
                                {
                                    "name": "Item1",
                                    "personId": "2"
                                }
                        """))
                // 3. Überprüfung der Ergebnisse
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("Item1")))
                .andExpect(jsonPath("$.personId", is(2)));
    }

    @Test
    public void checkPost_whenInvalidItem_thenIsBadRequest() throws Exception {

        mockMvc.perform(post(ItemController.PATH)
                        .contentType("application/json")
                        .content("""
                                {
                                    "wrongFieldName": "Item1"
                                }
                        """))
                // 3. Überprüfung der Ergebnisse
                .andExpect(status().isBadRequest());
    }

}
