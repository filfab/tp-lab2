package pl.example.library.repository.inmemory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import pl.example.library.domain.Book;
import pl.example.library.repository.BookRepository;

/**
 * Pure Fabrication + Protected Variations: szczegóły przechowywania w pamięci
 * są odseparowane od domeny przez interfejs BookRepository.
 */
public final class InMemoryBookRepository implements BookRepository {

    private final Map<Integer, Book> books = new HashMap<>();

    @Override
    public void save(Book book) {
        books.put(book.getId(), book);
    }

    @Override
    public Optional<Book> findById(int id) {
        return Optional.ofNullable(books.get(id));
    }

    @Override
    public Optional<Book> findByTitle(String title) {
        return books.values().stream()
                .filter(book -> book.getTitle().equalsIgnoreCase(title.trim()))
                .findFirst();
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }
}
