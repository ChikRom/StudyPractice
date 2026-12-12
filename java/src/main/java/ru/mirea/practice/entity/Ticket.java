package ru.mirea.practice.entity;

public class Ticket extends Entity {
    private final String licensee;
    private final String description;
    private final String priority;

    public Ticket(long id, String licensee, String description, String priority) {
        super(id, "open");
        this.licensee = licensee;
        this.description = description;
        this.priority = priority;
    }

    public String getLicensee() { return licensee; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }

    @Override
    public String getEntityType() { return "Ticket"; }

    @Override
    public String toString() {
        return "Ticket{id=" + getId() + ", licensee='" + licensee + "', status='" + getStatus() + "'}";
    }
}