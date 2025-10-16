package controllers;

import entities.Author;
import service.AuthorService;
import service.CloudinaryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;
    private final CloudinaryService cloudinaryService;

    public AuthorController(AuthorService authorService, CloudinaryService cloudinaryService) {
        this.authorService = authorService;
        this.cloudinaryService = cloudinaryService;
    }

    @GetMapping
    public ResponseEntity<?> all() {
        return ResponseEntity.ok(authorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(authorService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Author> create(@Valid @RequestBody Author author) {
        Author saved = authorService.save(author);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Author> update(@PathVariable UUID id, @Valid @RequestBody Author payload) {
        Author updated = authorService.update(id, payload);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        authorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/avatar")
    public ResponseEntity<?> uploadAvatar(@PathVariable UUID id,
                                          @RequestParam("file") MultipartFile file) {
        Author author = authorService.getById(id);
        try {
            String url = cloudinaryService.upload(file, "authors");
            author.setAvatar(url);
            authorService.save(author);
            return ResponseEntity.ok(Map.of("avatar", url));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Upload avatar fallito"));
        }
    }
}


