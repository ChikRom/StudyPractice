package ru.mirea.practice.entity;

public class Patch extends Entity {
    private final String version;
    private final String description;
    private final long ticketId;

    public Patch(long id, String version, String description, long ticketId) {
        super(id, "created");
        this.version = version;
        this.description = description;
        this.ticketId = ticketId;
    }

    public String getVersion() { return version; }
    public String getDescription() { return description; }
    public long getTicketId() { return ticketId; }

    @Override
    public String getEntityType() { return "Patch"; }

    @Override
    public String toString() {
        return "Patch{id=" + getId() + ", version='" + version + "', ticketId=" + ticketId + "}";
    }
}