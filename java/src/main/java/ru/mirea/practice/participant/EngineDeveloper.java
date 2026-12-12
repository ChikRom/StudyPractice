
package ru.mirea.practice.participant;

public class EngineDeveloper extends Participant {
    public EngineDeveloper(long id, String fullName) {
        super(id, fullName, "engine_developer");
    }
    @Override
    public String getRoleDescription() { return "Разработчик игрового движка"; }
}