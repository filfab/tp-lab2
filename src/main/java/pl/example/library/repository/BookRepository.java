package pl.example.library.repository;

import java.util.List;
import java.util.Optional;

import pl.example.library.domain.Book;

public interface BookRepository {

    void save(Book book);

    Optional<Book> findById(int id);

    Optional<Book> findByTitle(String title);

    List<Book> findAll();
}
