package entities;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "blog_posts")
public class BlogPost {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    private String title;

    @Column(length = 20000)
    private String content;

    private Integer readingTime;

    private String cover;

    private OffsetDateTime createdAt;

    @Column(name = "category")
    private String category;

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", columnDefinition = "uuid")
    private Author author;

    public BlogPost() {
        this.id = UUID.randomUUID();
        this.createdAt = OffsetDateTime.now();
    }

    public BlogPost(String title, String content, Integer readingTime) {
        this();
        this.title = title;
        this.content = content;
        this.readingTime = readingTime;
        this.cover = "https://picsum.photos/seed/" + this.id + "/600/300";
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Integer getReadingTime() { return readingTime; }
    public void setReadingTime(Integer readingTime) { this.readingTime = readingTime; }

    public String getCover() { return cover; }
    public void setCover(String cover) { this.cover = cover; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}
