package src;

import java.time.Instant;

public class Note {

    private final String name;
    private String text;
    private String author;
    private final Instant creationDate;
    private Instant updateDate;

    // Конструктор с автором
    public Note(String name, String text, String author) {
        this.name = name;
        this.text = text;
        this.author = author;
        this.creationDate = Instant.now();
        this.updateDate = null; // пока не обновлялось
    }

    // Конструктор без автора (для обратной совместимости)
    public Note(String name, String text) {
        this(name, text, "unknown");
    }

    public void setText(String text) {
        this.text = text;
        this.updateDate = Instant.now();
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    // Геттеры
    public String getName() { return name; }
    public String getText() { return text; }
    public String getAuthor() { return author; }
    public Instant getCreationDate() { return creationDate; }
    public Instant getUpdateDate() { return updateDate; }
}