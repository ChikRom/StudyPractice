package ru.mirea.practice.entity;

public class Requirement extends Entity {
    private String title;
    private String description;
    private String priority;
    private int version;

    public Requirement(long id, String title, String description, String priority) {
        super(id, "new");
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.version = 1;
    }

    public void incrementVersion() { this.version++; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public int getVersion() { return version; }

    @Override
    public String getEntityType() { return "Requirement"; }

    @Override
    public String toString() {
        return "Requirement{id=" + getId() + ", title='" + title + "', version=" + version + "}";
    }
}