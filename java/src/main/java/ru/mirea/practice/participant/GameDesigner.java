package ru.mirea.practice.participant;

public class GameDesigner extends Participant {
    public GameDesigner(long id, String fullName) {
        super(id, fullName, "game_designer");
    }
    @Override
    public String getRoleDescription() { return "Геймдизайнер"; }
}