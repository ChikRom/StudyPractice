package ru.mirea.practice.repository;

import ru.mirea.practice.entity.Entity;

import java.util.List;
import java.util.Optional;

public interface Repository<T extends Entity> {
    void save(T entity);
    Optional<T> findById(long id);
    List<T> findAll();
    void delete(long id);
    void clear();
}