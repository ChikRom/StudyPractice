package ru.mirea.practice.participant;

public class QaEngineer extends Participant {
    public QaEngineer(long id, String fullName) {
        super(id, fullName, "qa");
    }
    @Override
    public String getRoleDescription() { return "Тестировщик (QA)"; }
}