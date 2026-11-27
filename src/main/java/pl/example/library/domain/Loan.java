package pl.example.library.domain;

import java.time.LocalDateTime;

/**
 * Encapsuluje fakt wypożyczenia.
 * High Cohesion: obiekt przechowuje tylko dane jednego wypożyczenia.
 */
public final class Loan {

    private final int id;

    private final int readerId;

    private final int copyId;
    
    private final LocalDateTime borrowedAt;

    public Loan(int id, int readerId, int copyId) {
        this.id = id;
        this.readerId = readerId;
        this.copyId = copyId;
        this.borrowedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public int getReaderId() {
        return readerId;
    }

    public int getCopyId() {
        return copyId;
    }

    public LocalDateTime getBorrowedAt() {
        return borrowedAt;
    }

    @Override
    public String toString() {
        return id + ": czytelnik=" + readerId + ", egzemplarz=" + copyId
                + ", data=" + borrowedAt;
    }
}
