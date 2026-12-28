package com.mohaned.reservehub.repository;

import java.util.*;
import java.util.function.Function;

public class InMemoryRepository<T, ID> implements Repository<T,ID>{

    private final Map<ID, T> storage = new LinkedHashMap<>();

    private final Function<T, ID> idOf;

    public InMemoryRepository(Function<T, ID> idOf){
        this.idOf = Objects.requireNonNull(idOf);
    }

    @Override
    public T save(T entity) {
        Objects.requireNonNull(entity);
        ID id = Objects.requireNonNull(idOf.apply(entity));
        storage.put(id, entity);
        return entity;
    }

    @Override
    public List<T> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public Optional<T> findById(ID id) {
        Objects.requireNonNull(id);
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public boolean deleteById(ID id) {
        Objects.requireNonNull(id);
        return storage.remove(id) != null;
    }

    @Override
    public int count() {
        return storage.size();
    }
}
