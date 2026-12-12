
package ru.mirea.practice.service;

import ru.mirea.practice.entity.Requirement;

public interface RequirementService {
    Requirement register(long id, String title, String description, String priority);
}