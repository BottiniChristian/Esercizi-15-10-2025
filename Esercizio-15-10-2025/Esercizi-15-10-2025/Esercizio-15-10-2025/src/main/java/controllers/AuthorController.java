package controllers;

import entities.Author;
import service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService svc;

    public AuthorController(AuthorService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<Author> all() {
        return svc.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(svc.getById(id));
    }

    @PostMapping
    public ResponseEntity<Author> create(@Valid @RequestBody Author author) {
        Author saved = svc.save(author);
        return ResponseEntity.created(URI.create("/authors/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Author> update(@PathVariable UUID id, @Valid @RequestBody Author payload) {
        Author existing = svc.getById(id);
        if (payload.getNome() != null) existing.setNome(payload.getNome());
        if (payload.getCognome() != null) existing.setCognome(payload.getCognome());
        if (payload.getEmail() != null) existing.setEmail(payload.getEmail());
        if (payload.getDataDiNascita() != null) existing.setDataDiNascita(payload.getDataDiNascita());
        Author saved = svc.save(existing);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}

