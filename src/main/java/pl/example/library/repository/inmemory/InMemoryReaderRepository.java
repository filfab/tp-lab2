package pl.example.library.repository.inmemory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import pl.example.library.domain.Reader;
import pl.example.library.repository.ReaderRepository;

public final class InMemoryReaderRepository implements ReaderRepository {
    private final Map<Integer, Reader> readers = new HashMap<>();

    @Override
    public void save(Reader reader) {
        readers.put(reader.getId(), reader);
    }

    @Override
    public Optional<Reader> findById(int id) {
        return Optional.ofNullable(readers.get(id));
    }

    @Override
    public List<Reader> findAll() {
        return new ArrayList<>(readers.values());
    }
}
