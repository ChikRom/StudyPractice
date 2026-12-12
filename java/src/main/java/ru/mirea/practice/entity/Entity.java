package ru.mirea.practice.entity;

import java.time.LocalDateTime;

public abstract class Entity {
    private final long id;
    private final LocalDateTime createdAt;
    private String status;

    protected Entity(long id, String status) {
        this.id = id;
        this.createdAt = LocalDateTime.now();
        this.status = status;
    }

    public long getId() { return id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public abstract String getEntityType();

    @Override
    public String toString() {
        return getEntityType() + "{id=" + id + ", status='" + status + "'}";
    }
}