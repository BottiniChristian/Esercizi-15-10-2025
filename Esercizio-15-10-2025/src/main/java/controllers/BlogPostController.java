package controllers;

import entities.BlogPost;
import service.BlogPostService;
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
@RequestMapping("/blogPosts")
public class BlogPostController {

    private final BlogPostService blogPostService;
    private final CloudinaryService cloudinaryService;

    public BlogPostController(BlogPostService blogPostService, CloudinaryService cloudinaryService) {
        this.blogPostService = blogPostService;
        this.cloudinaryService = cloudinaryService;
    }

    @GetMapping
    public ResponseEntity<?> all() {
        return ResponseEntity.ok(blogPostService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogPost> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(blogPostService.getById(id));
    }

    @PostMapping
    public ResponseEntity<BlogPost> create(@Valid @RequestBody BlogPost payload) {
        BlogPost created = blogPostService.save(payload);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlogPost> update(@PathVariable UUID id, @RequestBody BlogPost payload) {
        BlogPost updated = blogPostService.update(id, payload);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        blogPostService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/cover")
    public ResponseEntity<?> uploadCover(@PathVariable UUID id,
                                         @RequestParam("file") MultipartFile file) {
        BlogPost post = blogPostService.getById(id);
        try {
            String url = cloudinaryService.upload(file, "blog_posts");
            post.setCover(url);
            blogPostService.save(post);
            return ResponseEntity.ok(Map.of("cover", url));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Upload cover fallito"));
        }
    }
}


