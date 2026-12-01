import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

public final class InMemoryRepository<T, ID> implements CrudRepository<T, ID> {
    private final Map<ID, T> store = new LinkedHashMap<>();
    private final Function<? super T, ? extends ID> idExtractor;

    public InMemoryRepository(Function<? super T, ? extends ID> idExtractor) {
        this.idExtractor = Objects.requireNonNull(idExtractor);
    }

    @Override public T save(T entity) {
        Objects.requireNonNull(entity);
        ID id = Objects.requireNonNull(idExtractor.apply(entity), "entity id");
        store.put(id, entity);
        return entity;
    }

    @Override public Optional<T> findById(ID id) {
        return Optional.ofNullable(store.get(Objects.requireNonNull(id)));
    }

    @Override public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override public boolean deleteById(ID id) {
        return store.remove(Objects.requireNonNull(id)) != null;
    }
}
