package ru.mirea.practice.entity;

public class Task extends Entity {
    private String title;
    private String description;
    private String priority;
    private Long assigneeId;

    public Task(long id, String title, String description, String priority) {
        super(id, "open");
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public Long getAssigneeId() { return assigneeId; }
    public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }

    @Override
    public String getEntityType() { return "Task"; }

    @Override
    public String toString() {
        return "Task{id=" + getId() + ", title='" + title + "', assigneeId=" + assigneeId + "}";
    }
}