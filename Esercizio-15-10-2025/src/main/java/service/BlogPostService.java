package service;

import entities.BlogPost;
import repositories.BlogPostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BlogPostService {

    private final BlogPostRepository blogPostRepository;

    public BlogPostService(BlogPostRepository blogPostRepository) {
        this.blogPostRepository = blogPostRepository;
    }

    //ritorna tutti i post
    public List<BlogPost> findAll() {
        return blogPostRepository.findAll();
    }

    //ritorna un post specifico
    public BlogPost getById(UUID id) {
        return blogPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BlogPost non trovato con ID: " + id));
    }

    //crea o aggiorna un post
    public BlogPost save(BlogPost post) {
        return blogPostRepository.save(post);
    }

    //aggiorna un post esistente
    public BlogPost update(UUID id, BlogPost updatedPost) {
        BlogPost existing = getById(id);
        existing.setTitle(updatedPost.getTitle());
        existing.setContent(updatedPost.getContent());
        existing.setCategory(updatedPost.getCategory());
        existing.setReadingTime(updatedPost.getReadingTime());
        return blogPostRepository.save(existing);
    }

    //cancella un post
    public void delete(UUID id) {
        BlogPost existing = getById(id);
        blogPostRepository.delete(existing);
    }
}


