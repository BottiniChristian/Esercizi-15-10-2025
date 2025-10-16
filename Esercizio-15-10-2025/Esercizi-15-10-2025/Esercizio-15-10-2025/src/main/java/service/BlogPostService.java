package service;

import payload.BlogPostCreateDTO;
import exception.ResourceNotFoundException;
import entities.Author;
import entities.BlogPost;
import repositories.AuthorRepository;
import repositories.BlogPostRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.UUID;

@Service
public class BlogPostService {

    private final BlogPostRepository postRepository;
    private final AuthorRepository authorRepository;

    public BlogPostService(BlogPostRepository postRepository, AuthorRepository authorRepository) {
        this.postRepository = postRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public BlogPost create(BlogPostCreateDTO dto) {
        UUID authorId = dto.getAuthorId();
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author non trovato con id: " + authorId));

        BlogPost post = new BlogPost(dto.getTitle(), dto.getContent(), dto.getReadingTime());
        post.setAuthor(author);
        return postRepository.save(post);
    }

    public Page<BlogPost> findAllPaged(int page, int size, String[] sort) {
        Sort sorting = Sort.unsorted();
        if (sort != null && sort.length > 0) {
            // sort param come ["createdAt,desc"] o ["createdAt,asc","title,asc"]
            for (String s : sort) {
                String[] parts = s.split(",");
                if (parts.length == 2) {
                    sorting = sorting.and(Sort.by(Sort.Direction.fromString(parts[1].trim()), parts[0].trim()));
                } else {
                    sorting = sorting.and(Sort.by(parts[0].trim()));
                }
            }
        }
        Pageable pageable = PageRequest.of(page, size, sorting);
        return postRepository.findAll(pageable);
    }

    public BlogPost getById(UUID id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BlogPost non trovato con id: " + id));
    }

    public BlogPost update(UUID id, BlogPost payload) {
        BlogPost existing = getById(id);
        if (payload.getTitle() != null) existing.setTitle(payload.getTitle());
        if (payload.getContent() != null) existing.setContent(payload.getContent());
        if (payload.getReadingTime() != null) existing.setReadingTime(payload.getReadingTime());
        return postRepository.save(existing);
    }

    public void delete(UUID id) {
        if (!postRepository.existsById(id)) throw new ResourceNotFoundException("BlogPost non trovato con id: " + id);
        postRepository.deleteById(id);
    }
}

