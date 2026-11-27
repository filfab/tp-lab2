package pl.example.library.application;

import java.util.List;

import pl.example.library.domain.Book;
import pl.example.library.domain.BookCopy;
import pl.example.library.domain.Loan;
import pl.example.library.domain.Reader;
import pl.example.library.repository.BookRepository;
import pl.example.library.repository.LoanRepository;
import pl.example.library.repository.ReaderRepository;

/**
 * Controller GRASP: przyjmuje żądania z UI i koordynuje przypadki użycia.
 * Low Coupling / Dependency Inversion: zależy od interfejsów repozytoriów,
 * a nie od konkretnego sposobu zapisu danych.
 * High Cohesion: zawiera tylko operacje systemowe biblioteki.
 */
public final class LibraryService {

    private final BookRepository bookRepository;

    private final ReaderRepository readerRepository;

    private final LoanRepository loanRepository;

    private int nextBookId = 1;

    private int nextCopyId = 1;

    private int nextReaderId = 1;

    private int nextLoanId = 1;

    public LibraryService(
            BookRepository bookRepository,
            ReaderRepository readerRepository,
            LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
        this.loanRepository = loanRepository;
    }

    public Book addBook(String title, String author) {
        if (bookRepository.findByTitle(title).isPresent()) {
            throw new IllegalArgumentException("Tytuł już istnieje.");
        }
        Book book = new Book(nextBookId++, title, author);
        bookRepository.save(book);
        return book;
    }

    public BookCopy addCopy(int bookId) {
        Book book = getBook(bookId);
        BookCopy copy = book.addCopy(nextCopyId++);
        bookRepository.save(book);
        return copy;
    }

    public Reader addReader(String name) {
        Reader reader = new Reader(nextReaderId++, name);
        readerRepository.save(reader);
        return reader;
    }

    public Loan borrowBook(int readerId, int bookId) {
        Reader reader = getReader(readerId);
        Book book = getBook(bookId);
        BookCopy copy = book.findAvailableCopy();
        Loan loan = reader.borrow(copy, nextLoanId++);
        bookRepository.save(book);
        readerRepository.save(reader);
        loanRepository.save(loan);
        return loan;
    }

    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    public List<Reader> getReaders() {
        return readerRepository.findAll();
    }

    public List<Loan> getLoans() {
        return loanRepository.findAll();
    }

    private Book getBook(int bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono książki."));
    }

    private Reader getReader(int readerId) {
        return readerRepository.findById(readerId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono czytelnika."));
    }
}
