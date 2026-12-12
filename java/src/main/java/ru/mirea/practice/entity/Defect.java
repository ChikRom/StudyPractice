package ru.mirea.practice.entity;

public class Defect extends Entity {
    private String title;
    private String description;
    private int severity;
    private int frequency;
    private int impact;
    private int priority;

    public Defect(long id, String title, String description, int severity, int frequency, int impact) {
        super(id, "open");
        this.title = title;
        this.description = description;
        this.severity = severity;
        this.frequency = frequency;
        this.impact = impact;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getSeverity() { return severity; }
    public int getFrequency() { return frequency; }
    public int getImpact() { return impact; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    @Override
    public String getEntityType() { return "Defect"; }

    @Override
    public String toString() {
        return "Defect{id=" + getId() + ", title='" + title + "', priority=" + priority + "}";
    }
}