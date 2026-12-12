package ru.mirea.practice.entity;

public class Build extends Entity {
    private String version;
    private String commitHash;

    public Build(long id, String version, String commitHash) {
        super(id, "created");
        this.version = version;
        this.commitHash = commitHash;
    }

    public String getVersion() { return version; }
    public String getCommitHash() { return commitHash; }

    @Override
    public String getEntityType() { return "Build"; }

    @Override
    public String toString() {
        return "Build{id=" + getId() + ", version='" + version + "', status='" + getStatus() + "'}";
    }
}