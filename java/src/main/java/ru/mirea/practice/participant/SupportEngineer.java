package ru.mirea.practice.participant;

public class SupportEngineer extends Participant {
    public SupportEngineer(long id, String fullName) {
        super(id, fullName, "support_engineer");
    }
    @Override
    public String getRoleDescription() { return "Сопровождающий инженер"; }
}