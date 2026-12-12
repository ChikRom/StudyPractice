package ru.mirea.practice.service;

import ru.mirea.practice.entity.Task;
import ru.mirea.practice.participant.Participant;
import java.util.List;
import java.util.Map;

public interface TaskAssignmentService {
    Map<Long, Long> assign(List<Task> tasks, List<Participant> participants);
}