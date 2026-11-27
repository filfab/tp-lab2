package pl.example.library.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Information Expert: czytelnik zarządza listą swoich wypożyczeń.
 * Creator: Reader tworzy Loan, bo posiada dane czytelnika potrzebne do wypożyczenia.
 */
public final class Reader {

    private final int id;

    private final String name;

    private final List<Loan> loans = new ArrayList<>();

    public Reader(int id, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Imię i nazwisko nie może być puste.");
        }
        this.id = id;
        this.name = name.trim();
    }

    public Loan borrow(BookCopy copy, int loanId) {
        copy.markAsBorrowed();
        Loan loan = new Loan(loanId, id, copy.getId());
        loans.add(loan);
        return loan;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    @Override
    public String toString() {
        return id + ": " + name + " [wypożyczenia: " + loans.size() + "]";
    }
}
