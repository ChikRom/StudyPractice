package ru.mirea.practice.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.mirea.practice.entity.*;
import ru.mirea.practice.participant.*;
import ru.mirea.practice.repository.InMemoryRepository;
import ru.mirea.practice.service.impl.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты сервисов предметной области")
class ServiceTest {

    // TC-01, TC-02, TC-03: RequirementService

    @Test
    @DisplayName("TC-01: Создание требования с version=1")
    void tc01_createRequirement() {
        var repo = new InMemoryRepository<Requirement>();
        var service = new RequirementServiceImpl(repo);
        var r = service.register(1, "A", "d", "high");
        assertEquals(1, r.getVersion());
        assertEquals("new", r.getStatus());
    }

    @Test
    @DisplayName("TC-02: Повторная регистрация повышает версию до 2")
    void tc02_requirementVersioning() {
        var repo = new InMemoryRepository<Requirement>();
        var service = new RequirementServiceImpl(repo);
        service.register(1, "A", "d", "high");
        var r2 = service.register(1, "A", "d2", "high");
        assertEquals(2, r2.getVersion());
        assertEquals("d2", r2.getDescription());
    }

    @Test
    @DisplayName("TC-03: Новое требование при отсутствии в репозитории")
    void tc03_newRequirementWhenNotFound() {
        var repo = new InMemoryRepository<Requirement>();
        var service = new RequirementServiceImpl(repo);
        var r = service.register(2, "B", "d", "low");
        assertEquals(1, r.getVersion());
        assertEquals(2, r.getId());
    }

    // TC-04…TC-07: TaskAssignmentService

    @Test
    @DisplayName("TC-04: Две задачи распределяются между двумя разработчиками")
    void tc04_distributeTwoTasksBetweenTwoDevs() {
        var taskRepo = new InMemoryRepository<Task>();
        var service = new TaskAssignmentServiceImpl(taskRepo);
        List<Task> tasks = List.of(
                new Task(1, "T1", "d", "high"),
                new Task(2, "T2", "d", "high"));
        List<Participant> participants = List.of(
                new EngineDeveloper(1, "D1"),
                new EngineDeveloper(2, "D2"));
        var assignments = service.assign(tasks, participants);
        assertNotEquals(assignments.get(1L), assignments.get(2L));
    }

    @Test
    @DisplayName("TC-05: Три задачи на двух разработчиков — загрузка 2/1")
    void tc05_threeTasksTwoDevs() {
        var taskRepo = new InMemoryRepository<Task>();
        var service = new TaskAssignmentServiceImpl(taskRepo);
        List<Task> tasks = List.of(
                new Task(1, "T1", "d", "high"),
                new Task(2, "T2", "d", "high"),
                new Task(3, "T3", "d", "high"));
        Participant d1 = new EngineDeveloper(1, "D1");
        Participant d2 = new EngineDeveloper(2, "D2");
        List<Participant> participants = List.of(d1, d2);
        service.assign(tasks, participants);
        int totalLoad = d1.getLoad() + d2.getLoad();
        assertEquals(3, totalLoad);
        assertTrue(Math.abs(d1.getLoad() - d2.getLoad()) <= 1);
    }

    @Test
    @DisplayName("TC-06: Нет подходящих исполнителей — пустая карта")
    void tc06_noSuitableParticipants() {
        var taskRepo = new InMemoryRepository<Task>();
        var service = new TaskAssignmentServiceImpl(taskRepo);
        List<Task> tasks = List.of(new Task(1, "T1", "d", "high"));
        List<Participant> participants = List.of(new QaEngineer(1, "Q1"));
        var assignments = service.assign(tasks, participants);
        assertTrue(assignments.isEmpty());
    }

    @Test
    @DisplayName("TC-07: Назначение задачи меняет статус на in_progress")
    void tc07_assignmentChangesStatus() {
        var taskRepo = new InMemoryRepository<Task>();
        var service = new TaskAssignmentServiceImpl(taskRepo);
        Task task = new Task(1, "T1", "d", "high");
        List<Participant> participants = List.of(new EngineDeveloper(1, "D1"));
        service.assign(List.of(task), participants);
        assertEquals("in_progress", task.getStatus());
        assertNotNull(task.getAssigneeId());
    }

    // TC-08…TC-11: ReleaseService

    @Test
    @DisplayName("TC-08: Критический открытый дефект блокирует релиз")
    void tc08_releaseBlockedByCriticalDefect() {
        var repo = new InMemoryRepository<Release>();
        var service = new ReleaseServiceImpl(repo);
        Build b = new Build(1, "1.0", "abc");
        b.setStatus("tested");
        List<Defect> defects = List.of(new Defect(1, "Crash", "d", 5, 4, 5));
        assertTrue(service.formRelease(1, "1.0", List.of(b), defects).isEmpty());
    }

    @Test
    @DisplayName("TC-09: Релиз формируется при отсутствии критических дефектов")
    void tc09_releaseSuccess() {
        var repo = new InMemoryRepository<Release>();
        var service = new ReleaseServiceImpl(repo);
        Build b = new Build(1, "1.0", "abc");
        b.setStatus("tested");
        List<Defect> defects = List.of(new Defect(1, "Minor", "d", 1, 1, 1));
        var rel = service.formRelease(1, "1.0", List.of(b), defects);
        assertTrue(rel.isPresent());
        assertEquals("released", rel.get().getStatus());
    }

    @Test
    @DisplayName("TC-10: Без протестированных сборок релиз не формируется")
    void tc10_noTestedBuilds() {
        var repo = new InMemoryRepository<Release>();
        var service = new ReleaseServiceImpl(repo);
        Build b = new Build(1, "1.0", "abc"); // status = created
        assertTrue(service.formRelease(1, "1.0", List.of(b), List.of()).isEmpty());
    }

    @Test
    @DisplayName("TC-11: В релиз входят только сборки со статусом tested")
    void tc11_releaseIncludesOnlyTested() {
        var repo = new InMemoryRepository<Release>();
        var service = new ReleaseServiceImpl(repo);
        Build b1 = new Build(1, "1.0", "abc"); b1.setStatus("tested");
        Build b2 = new Build(2, "1.1", "def"); b2.setStatus("tested");
        Build b3 = new Build(3, "1.2", "ghi"); b3.setStatus("failed");
        var rel = service.formRelease(1, "1.0", List.of(b1, b2, b3), List.of());
        assertTrue(rel.isPresent());
        assertEquals(List.of(1L, 2L), rel.get().getBuildIds());
    }

    // TC-12…TC-14: DefectService

    @Test
    @DisplayName("TC-12: Расчёт приоритета дефекта")
    void tc12_defectPriorityCalculation() {
        var service = new DefectServiceImpl();
        Defect d = new Defect(1, "X", "d", 3, 2, 1);
        assertEquals(3 * 3 + 2 * 2 + 1, service.calculatePriority(d));
    }

    @Test
    @DisplayName("TC-13: Сортировка дефектов по убыванию приоритета")
    void tc13_prioritizeSortsDesc() {
        var service = new DefectServiceImpl();
        Defect low = new Defect(1, "Low", "d", 1, 1, 1);
        Defect high = new Defect(2, "High", "d", 5, 5, 5);
        var result = service.prioritize(List.of(low, high));
        assertEquals(2, result.get(0).getId());
    }

    @Test
    @DisplayName("TC-14: Приоритизация обновляет поле priority")
    void tc14_prioritizeUpdatesPriorityField() {
        var service = new DefectServiceImpl();
        Defect d1 = new Defect(1, "A", "d", 2, 2, 2);
        Defect d2 = new Defect(2, "B", "d", 4, 3, 1);
        service.prioritize(List.of(d1, d2));
        assertTrue(d1.getPriority() > 0);
        assertTrue(d2.getPriority() > 0);
    }

    // TC-15, TC-16: TicketService

    @Test
    @DisplayName("TC-15: Обработка обращения создаёт патч")
    void tc15_ticketProcessingCreatesPatch() {
        var ticketRepo = new InMemoryRepository<Ticket>();
        var patchRepo = new InMemoryRepository<Patch>();
        var service = new TicketServiceImpl(ticketRepo, patchRepo);
        Ticket ticket = new Ticket(1, "L", "desc", "high");
        ticketRepo.save(ticket);
        var patch = service.processTicket(1, 10, "1.0.1");
        assertTrue(patch.isPresent());
        assertEquals(1, patch.get().getTicketId());
        assertEquals("in_progress", ticket.getStatus());
    }

    @Test
    @DisplayName("TC-16: Обработка несуществующего обращения возвращает empty")
    void tc16_ticketNotFound() {
        var ticketRepo = new InMemoryRepository<Ticket>();
        var patchRepo = new InMemoryRepository<Patch>();
        var service = new TicketServiceImpl(ticketRepo, patchRepo);
        assertTrue(service.processTicket(999, 10, "1.0.1").isEmpty());
    }
}