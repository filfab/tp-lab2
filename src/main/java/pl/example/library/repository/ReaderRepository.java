package pl.example.library.repository;

import java.util.List;
import java.util.Optional;

import pl.example.library.domain.Reader;

public interface ReaderRepository {

    void save(Reader reader);

    Optional<Reader> findById(int id);

    List<Reader> findAll();
}
