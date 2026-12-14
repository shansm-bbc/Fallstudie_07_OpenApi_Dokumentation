package ch.bbcag.backend.todolist.tag;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping(TagController.PATH)
public class TagController {
    public static final String PATH = "/tags";

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get tag by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tag found", content = @Content(schema = @Schema(implementation = TagResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Tag not found", content = @Content)
    })
    public ResponseEntity<?> findById(@Parameter(description = "Id of tag to get") @PathVariable("id") Long id) {
        try {
            Tag tag = tagService.findById(id);
            return ResponseEntity.ok(TagMapper.toResponseDTO(tag));
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag was not found");
        }
    }

    @PostMapping
    @Operation(summary = "Create a tag")
    @ApiResponses(value ={
            @ApiResponse(responseCode = "200", description = "Tag created", content = @Content(schema = @Schema(implementation = TagResponseDTO.class))),
            @ApiResponse(responseCode = "409", description = "Conflict", content = @Content)
    })
    public ResponseEntity<?> insert(@Parameter(description = "Tag Request Body") @Valid @RequestBody TagRequestDTO newTagDTO) {
        try {
            Tag newTag = TagMapper.fromRequestDTO(newTagDTO);
            Tag savedTag = tagService.insert(newTag);
            return ResponseEntity.status(HttpStatus.CREATED).body(TagMapper.toResponseDTO(savedTag));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tag could not be created");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a Tag")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tag deleted", content = @Content(schema = @Schema(implementation = TagResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Tag not found", content = @Content),
            @ApiResponse(responseCode = "409", description = "Conflict", content = @Content)
    })
    public ResponseEntity<?> delete(@Parameter(description = "Id of Tag") @PathVariable("id") Long id) {
        try {
            tagService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tag could not be deleted");
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag was not found");
        }
    }

    @GetMapping
    @Operation(summary = "Get Tag by name")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tags found", content = @Content(schema = @Schema(implementation = TagResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Tags not found", content = @Content)
    })
    public ResponseEntity<?> findTags(@RequestParam(required = false) String name) {
        List<Tag> tags = name != null
                ? tagService.findByName(name)
                : tagService.findAll();

        return ResponseEntity.ok(tags.stream()
                .map(TagMapper::toResponseDTO)
                .toList());
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Update a Tag")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tag was updated successfully", content =  @Content(schema = @Schema(implementation = TagResponseDTO.class))),
            @ApiResponse(responseCode = "409", description = "There was a conflict while updating", content = @Content)
    })
    public ResponseEntity<?> update(@RequestBody TagRequestDTO updateTagDTO, @PathVariable Long id) {
        try {
            Tag updateTag = TagMapper.fromRequestDTO(updateTagDTO);
            Tag savedTag = tagService.update(updateTag, id);
            return ResponseEntity.ok(TagMapper.toResponseDTO(savedTag));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tag could not be created");
        }
    }
}
