package pl.example.library.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Information Expert: książka zna swoje egzemplarze i ich dostępność.
 * Creator: Book tworzy BookCopy, bo agreguje egzemplarze.
 * High Cohesion: odpowiedzialność klasy ogranicza się do stanu tytułu i egzemplarzy.
 */
public final class Book {

    private final int id;

    private final String title;

    private final String author;
    
    private final List<BookCopy> copies = new ArrayList<>();

    public Book(int id, String title, String author) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Tytuł nie może być pusty.");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Autor nie może być pusty.");
        }
        this.id = id;
        this.title = title.trim();
        this.author = author.trim();
    }

    public BookCopy addCopy(int copyId) {
        BookCopy copy = new BookCopy(copyId, id);
        copies.add(copy);
        return copy;
    }

    public boolean hasAvailableCopy() {
        return copies.stream().anyMatch(BookCopy::isAvailable);
    }

    public BookCopy findAvailableCopy() {
        return copies.stream()
                .filter(BookCopy::isAvailable)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Brak dostępnego egzemplarza."));
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public List<BookCopy> getCopies() {
        return Collections.unmodifiableList(copies);
    }

    @Override
    public String toString() {
        long available = copies.stream().filter(BookCopy::isAvailable).count();
        return id + ": " + title + " — " + author
                + " [egzemplarze: " + copies.size() + ", dostępne: " + available + "]";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Book book)) {
            return false;
        }
        return id == book.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
