package ch.bbcag.backend.todolist.tag;

import ch.bbcag.backend.todolist.FailedValidationException;
import jakarta.persistence.EntityNotFoundException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TagService {
    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> findAll() {
        return tagRepository.findAll();
    }

    public Tag findById(Long id) {
        return tagRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    public List<Tag> findByName(String name) {
        return tagRepository.findByName(name);
    }

    public Tag insert(Tag tag) {
        return tagRepository.save(tag);
    }

    public Tag update(Tag changingTag, Long id) {
        Tag existingTag = this.findById(id);
        mergeTags(existingTag, changingTag);
        return tagRepository.save(existingTag);
    }

    public void deleteById(Long id) {
        findById(id); // throws exception if not found
        tagRepository.deleteById(id);
    }


    private void mergeTags(Tag existingTag, Tag changingTag) {
        Map<String, List<String>> errors = new HashMap<>();

        if (changingTag.getName() != null) {
            if (StringUtils.isNotBlank(changingTag.getName()) && StringUtils.length(changingTag.getName()) <= 100) {
                existingTag.setName(changingTag.getName());
            } else {
                errors.put("name", List.of("Name must not be empty nor longer than 100."));
            }
        }

        if (!errors.isEmpty()) {
            throw new FailedValidationException(errors);
        }
    }
}
