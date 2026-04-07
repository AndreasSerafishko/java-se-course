import java.time.Instant;

public class Note {

    private final String name;

    private String text;

    final String author;

    private final Instant creationDate;

    Instant updateDate;

    public Note(String name, String text, String author) {
        this.name = name;
        this.text = text;
        this.author = author;
        this.creationDate = Instant.now();
    }

    public String getName() {
        return name;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
        this.updateDate = Instant.now();
    }

    public String getAuthor() {
        return author;
    }

    public Instant getCreationDate() {
        return creationDate;
    }
}
