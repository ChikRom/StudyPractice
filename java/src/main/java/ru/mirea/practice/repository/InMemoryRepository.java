package ru.mirea.practice.repository;

import ru.mirea.practice.entity.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRepository<T extends Entity> implements Repository<T> {
    private final Map<Long, T> storage = new ConcurrentHashMap<>();

    @Override
    public void save(T entity) { storage.put(entity.getId(), entity); }

    @Override
    public Optional<T> findById(long id) { return Optional.ofNullable(storage.get(id)); }

    @Override
    public List<T> findAll() { return new ArrayList<>(storage.values()); }

    @Override
    public void delete(long id) { storage.remove(id); }

    @Override
    public void clear() { storage.clear(); }
}