package payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class BlogPostCreateDTO {

    @NotBlank(message = "Il titolo è obbligatorio")
    private String title;

    @NotBlank(message = "Il contenuto è obbligatorio")
    private String content;

    @NotNull(message = "readingTime (in minuti) è obbligatorio")
    private Integer readingTime;

    @NotNull(message = "authorId è obbligatorio")
    private UUID authorId;

    public BlogPostCreateDTO() {}

    // getters & setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Integer getReadingTime() { return readingTime; }
    public void setReadingTime(Integer readingTime) { this.readingTime = readingTime; }

    public UUID getAuthorId() { return authorId; }
    public void setAuthorId(UUID authorId) { this.authorId = authorId; }
}
