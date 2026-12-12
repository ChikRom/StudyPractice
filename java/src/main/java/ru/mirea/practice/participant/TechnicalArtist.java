package ru.mirea.practice.participant;

public class TechnicalArtist extends Participant {
    public TechnicalArtist(long id, String fullName) {
        super(id, fullName, "technical_artist");
    }
    @Override
    public String getRoleDescription() { return "Технический художник"; }
}