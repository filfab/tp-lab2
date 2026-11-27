package pl.example.library.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BookTest {
    @Test
    void shouldFindAvailableCopy() {
        Book book = new Book(1, "Test", "Autor");
        BookCopy copy = book.addCopy(1);

        assertEquals(copy, book.findAvailableCopy());
        assertTrue(book.hasAvailableCopy());
    }

    @Test
    void shouldRejectEmptyTitle() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Book(1, " ", "Autor"));
    }
}
