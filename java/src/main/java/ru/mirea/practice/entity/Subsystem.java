package ru.mirea.practice.entity;

public class Subsystem extends Entity {
    private final String name;
    private final String description;

    public Subsystem(long id, String name, String description) {
        super(id, "planned");
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }

    @Override
    public String getEntityType() { return "Subsystem"; }

    @Override
    public String toString() {
        return "Subsystem{id=" + getId() + ", name='" + name + "', status='" + getStatus() + "'}";
    }
}