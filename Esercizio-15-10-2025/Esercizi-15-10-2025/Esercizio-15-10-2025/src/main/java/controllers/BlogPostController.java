package controllers;

import payload.BlogPostCreateDTO;
import entities.BlogPost;
import service.BlogPostService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostController {

    private final BlogPostService svc;

    public BlogPostController(BlogPostService svc) {
        this.svc = svc;
    }

    // Paginated + sorted endpoint:
    // GET /blogPosts?page=0&size=10&sort=createdAt,desc&sort=title,asc
    @GetMapping
    public Page<BlogPost> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String[] sort
    ) {
        return svc.findAllPaged(page, size, sort);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogPost> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(svc.getById(id));
    }

    @PostMapping
    public ResponseEntity<BlogPost> create(@Valid @RequestBody BlogPostCreateDTO dto) {
        BlogPost created = svc.create(dto);
        return ResponseEntity.created(URI.create("/blogPosts/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlogPost> update(@PathVariable UUID id, @RequestBody BlogPost payload) {
        BlogPost updated = svc.update(id, payload);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}

