package com.mohaned.reservehub.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    T save(T entity);
    List<T> findAll();
    Optional<T> findById(ID id);
    boolean deleteById(ID id);
    int count();
}
