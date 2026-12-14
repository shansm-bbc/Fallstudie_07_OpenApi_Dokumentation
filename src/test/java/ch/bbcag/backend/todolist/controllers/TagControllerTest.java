package ch.bbcag.backend.todolist.controllers;

import ch.bbcag.backend.todolist.tag.Tag;
import ch.bbcag.backend.todolist.tag.TagController;
import ch.bbcag.backend.todolist.tag.TagService;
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

@WebMvcTest(controllers = TagController.class)
@AutoConfigureMockMvc(addFilters = false)
public class TagControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TagService tagService;


    @Test
    public void checkPost_whenValidNewTag_thenIsCreated() throws Exception {

        // 1. Mockito Mocking
        Tag tag = new Tag();
        tag.setId(1L);
        tag.setName("Tag1");
        Mockito.when(tagService.insert(any(Tag.class))).thenReturn(tag);

        // 2. Ausführung des Tests mit mockMvc
        mockMvc.perform(post(TagController.PATH)
                        .contentType("application/json")
                        .content("""
                                {
                                    "name": "Tag1"
                                }
                        """))
                // 3. Überprüfung der Ergebnisse
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("Tag1")));
    }

    @Test
    public void checkPost_whenInvalidTag_thenIsBadRequest() throws Exception {

        mockMvc.perform(post(TagController.PATH)
                        .contentType("application/json")
                        .content("""
                                {
                                    "wrongFieldName": "Tag1"
                                }
                        """))
                // 3. Überprüfung der Ergebnisse
                .andExpect(status().isBadRequest());
    }

}
