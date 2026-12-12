
package ru.mirea.practice.service.impl;

import ru.mirea.practice.entity.Requirement;
import ru.mirea.practice.repository.Repository;
import ru.mirea.practice.service.RequirementService;

public class RequirementServiceImpl implements RequirementService {
    private final Repository<Requirement> repository;

    public RequirementServiceImpl(Repository<Requirement> repository) {
        this.repository = repository;
    }

    @Override
    public Requirement register(long id, String title, String description, String priority) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(title);
            existing.setDescription(description);
            existing.setPriority(priority);
            existing.incrementVersion();
            repository.save(existing);
            return existing;
        }).orElseGet(() -> {
            Requirement req = new Requirement(id, title, description, priority);
            repository.save(req);
            return req;
        });
    }
}