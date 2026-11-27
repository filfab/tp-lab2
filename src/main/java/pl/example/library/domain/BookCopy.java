package pl.example.library.domain;

/**
 * Information Expert: egzemplarz zna swój stan dostępności.
 * High Cohesion: klasa odpowiada wyłącznie za pojedynczy egzemplarz.
 */
public final class BookCopy {

    private final int id;

    private final int bookId;
    
    private boolean available = true;

    public BookCopy(int id, int bookId) {
        this.id = id;
        this.bookId = bookId;
    }

    public boolean isAvailable() {
        return available;
    }

    public void markAsBorrowed() {
        if (!available) {
            throw new IllegalStateException("Egzemplarz jest już wypożyczony.");
        }
        available = false;
    }

    public int getId() {
        return id;
    }

    public int getBookId() {
        return bookId;
    }

    @Override
    public String toString() {
        return "egzemplarz " + id + " (książka " + bookId + ", "
                + (available ? "dostępny" : "wypożyczony") + ")";
    }
}
