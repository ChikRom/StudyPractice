package ru.mirea.practice;

import ru.mirea.practice.entity.*;
import ru.mirea.practice.participant.*;
import ru.mirea.practice.repository.InMemoryRepository;
import ru.mirea.practice.service.impl.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // --- 3.1. Требования и версионирование ---
        System.out.println("=== Требования ===");
        var reqRepo = new InMemoryRepository<Requirement>();
        var reqService = new RequirementServiceImpl(reqRepo);
        var r1 = reqService.register(1, "Рендеринг 3D", "Поддержка 3D-графики", "high");
        System.out.println(r1);
        var r2 = reqService.register(1, "Рендеринг 3D", "Поддержка 3D-графики и шейдеров", "high");
        System.out.println(r2); // version = 2

        // --- 3.2. Назначение задач ---
        System.out.println("\n=== Назначение задач ===");
        var taskRepo = new InMemoryRepository<Task>();
        var taskService = new TaskAssignmentServiceImpl(taskRepo);
        List<Task> tasks = List.of(
                new Task(1, "Реализовать физику", "Твёрдые тела", "high"),
                new Task(2, "Реализовать анимацию", "Скелетная анимация", "medium"),
                new Task(3, "Реализовать аудио", "Пространственный звук", "low")
        );
        tasks.forEach(taskRepo::save);
        List<Participant> participants = List.of(
                new EngineDeveloper(1, "Иванов И.И."),
                new EngineDeveloper(2, "Петров П.П."),
                new QaEngineer(3, "Сидоров С.С.")
        );
        var assignments = taskService.assign(tasks, participants);
        System.out.println("Назначения (taskId -> participantId): " + assignments);

        // --- 3.3. Формирование релиза ---
        System.out.println("\n=== Релиз ===");
        var releaseRepo = new InMemoryRepository<Release>();
        var releaseService = new ReleaseServiceImpl(releaseRepo);
        List<Build> builds = List.of(
                new Build(1, "1.0.0", "abc123"),
                new Build(2, "1.0.1", "def456"),
                new Build(3, "1.0.2", "ghi789")
        );
        builds.get(0).setStatus("tested");
        builds.get(1).setStatus("tested");
        List<Defect> defects = List.of(
                new Defect(1, "Краш при загрузке", "Падение на старте", 2, 4, 5),
                new Defect(2, "Артефакты текстур", "Мерцание", 2, 3, 2)
        );
        var release = releaseService.formRelease(100, "1.0.0", builds, defects);
        System.out.println(release.orElse(null)); // empty: есть критический открытый дефект

        // --- 3.4. Приоритизация дефектов ---
        System.out.println("\n=== Приоритизация дефектов ===");
        var defectService = new DefectServiceImpl();
        defectService.prioritize(defects).forEach(System.out::println);

        // --- 3.5. Обращения и патчи ---
        System.out.println("\n=== Обращения лицензиатов ===");
        var ticketRepo = new InMemoryRepository<Ticket>();
        var patchRepo = new InMemoryRepository<Patch>();
        var ticketService = new TicketServiceImpl(ticketRepo, patchRepo);
        ticketRepo.save(new Ticket(1, "ООО Ромашка", "Не работает звук", "high"));
        ticketService.processTicket(1, 500, "1.0.1-patch")
                .ifPresent(System.out::println);
    }
}