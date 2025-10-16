package service;

import exception.ResourceNotFoundException;
import entities.Author;
import org.springframework.beans.factory.annotation.Autowired;
import repositories.AuthorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository authorRepository;

    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    public Author getById(UUID id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autore non trovato con id: " + id));
    }

    public Author save(Author author) {
        return authorRepository.save(author);
    }

    public Author update(UUID id, Author payload) {
        Author existing = getById(id);
        existing.setNome(payload.getNome());
        existing.setCognome(payload.getCognome());
        existing.setEmail(payload.getEmail());
        existing.setDataDiNascita(payload.getDataDiNascita());
        existing.setAvatar(payload.getAvatar());
        return authorRepository.save(existing);
    }

    public void delete(UUID id) {
        Author existing = getById(id);
        authorRepository.delete(existing);
    }
}


