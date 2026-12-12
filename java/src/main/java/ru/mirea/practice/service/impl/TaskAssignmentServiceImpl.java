package ru.mirea.practice.service.impl;

import ru.mirea.practice.entity.Task;
import ru.mirea.practice.participant.Participant;
import ru.mirea.practice.repository.Repository;
import ru.mirea.practice.service.TaskAssignmentService;

import java.util.*;

public class TaskAssignmentServiceImpl implements TaskAssignmentService {
    private final Repository<Task> taskRepository;

    public TaskAssignmentServiceImpl(Repository<Task> taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Map<Long, Long> assign(List<Task> tasks, List<Participant> participants) {
        Map<Long, Long> assignments = new LinkedHashMap<>();
        List<Participant> developers = new ArrayList<>(participants.stream()
                .filter(p -> "engine_developer".equals(p.getRole()))
                .toList());

        if (developers.isEmpty()) return assignments;

        for (Task task : tasks) {
            developers.sort(Comparator.comparingInt(Participant::getLoad));
            Participant chosen = developers.get(0);
            task.setAssigneeId(chosen.getId());
            task.setStatus("in_progress");
            taskRepository.save(task);
            chosen.incrementLoad();
            assignments.put(task.getId(), chosen.getId());
        }
        return assignments;
    }
}