package pl.example.library.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pl.example.library.repository.inmemory.InMemoryBookRepository;
import pl.example.library.repository.inmemory.InMemoryLoanRepository;
import pl.example.library.repository.inmemory.InMemoryReaderRepository;

class LibraryServiceTest {
    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService(
                new InMemoryBookRepository(),
                new InMemoryReaderRepository(),
                new InMemoryLoanRepository());
    }

    @Test
    void shouldAddBookAndMultipleCopies() {
        var book = service.addBook("Wiedźmin", "Andrzej Sapkowski");

        var first = service.addCopy(book.getId());
        var second = service.addCopy(book.getId());

        assertEquals(2, book.getCopies().size());
        assertTrue(first.isAvailable());
        assertTrue(second.isAvailable());
    }

    @Test
    void shouldAllowReaderToBorrowSeveralBooks() {
        var book1 = service.addBook("Igrzyska Śmierci", "Susane Collins");
        var book2 = service.addBook("1984", "Geroge Orwell");
        service.addCopy(book1.getId());
        service.addCopy(book2.getId());
        var reader = service.addReader("Jan Kowalski");

        service.borrowBook(reader.getId(), book1.getId());
        service.borrowBook(reader.getId(), book2.getId());

        assertEquals(2, reader.getLoans().size());
        assertEquals(2, service.getLoans().size());
    }

    @Test
    void shouldRejectBorrowingWhenNoCopyIsAvailable() {
        var book = service.addBook("Lalka", "Bolesław Prus");
        service.addCopy(book.getId());
        var firstReader = service.addReader("Jan Kowalski");
        var secondReader = service.addReader("Anna Nowak");

        service.borrowBook(firstReader.getId(), book.getId());

        assertThrows(
                IllegalStateException.class,
                () -> service.borrowBook(secondReader.getId(), book.getId()));
        assertFalse(book.hasAvailableCopy());
    }

    @Test
    void shouldRejectDuplicateTitle() {
        service.addBook("Dziady", "Adam Mickiewicz");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addBook("Dziady", "Inny autor"));
    }

    @Test
    void shouldRejectUnknownReader() {
        var book = service.addBook("Hobbit", "J.R.R Tolkien");
        service.addCopy(book.getId());

        assertThrows(
                IllegalArgumentException.class,
                () -> service.borrowBook(999, book.getId()));
    }
}
