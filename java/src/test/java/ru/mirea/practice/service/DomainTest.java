package ru.mirea.practice.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.mirea.practice.entity.Build;
import ru.mirea.practice.participant.*;
import ru.mirea.practice.repository.InMemoryRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты доменной модели и репозитория")
class DomainTest {

    @Test
    @DisplayName("TC-17: Полиморфизм — все наследники Participant возвращают описание роли")
    void tc17_participantPolymorphism() {
        List<Participant> participants = List.of(
                new EngineDeveloper(1, "D"),
                new TechnicalArtist(2, "TA"),
                new GameDesigner(3, "GD"),
                new QaEngineer(4, "QA"),
                new SupportEngineer(5, "SE"),
                new ProductManager(6, "PM"));
        for (Participant p : participants) {
            assertNotNull(p.getRoleDescription());
            assertFalse(p.getRoleDescription().isBlank());
        }
        long uniqueRoles = participants.stream().map(Participant::getRole).distinct().count();
        assertEquals(6, uniqueRoles);
    }

    @Test
    @DisplayName("TC-18: Репозиторий — save / findById / delete")
    void tc18_repositoryCrud() {
        var repo = new InMemoryRepository<Build>();
        Build b = new Build(1, "1.0", "abc");
        repo.save(b);
        assertTrue(repo.findById(1).isPresent());
        assertEquals(1, repo.findAll().size());
        repo.delete(1);
        assertTrue(repo.findById(1).isEmpty());
    }

    @Test
    @DisplayName("TC-19: Репозиторий — clear очищает хранилище")
    void tc19_repositoryClear() {
        var repo = new InMemoryRepository<Build>();
        repo.save(new Build(1, "1.0", "abc"));
        repo.save(new Build(2, "1.1", "def"));
        repo.clear();
        assertTrue(repo.findAll().isEmpty());
    }

    @Test
    @DisplayName("TC-20: findById несуществующего id возвращает empty")
    void tc20_findByIdNotFound() {
        var repo = new InMemoryRepository<Build>();
        assertTrue(repo.findById(999).isEmpty());
    }
}