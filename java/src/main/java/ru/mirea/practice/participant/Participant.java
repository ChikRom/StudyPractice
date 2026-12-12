package ru.mirea.practice.participant;

public abstract class Participant {
    private final long id;
    private final String fullName;
    private final String role;
    private int load;

    protected Participant(long id, String fullName, String role) {
        this.id = id;
        this.fullName = fullName;
        this.role = role;
        this.load = 0;
    }

    public long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }
    public int getLoad() { return load; }
    public void incrementLoad() { load++; }

    public abstract String getRoleDescription();
}