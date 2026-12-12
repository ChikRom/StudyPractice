
package ru.mirea.practice.entity;

import java.util.List;

public class Release extends Entity {
    private final String version;
    private final List<Long> buildIds;

    public Release(long id, String version, List<Long> buildIds) {
        super(id, "released");
        this.version = version;
        this.buildIds = buildIds;
    }

    public String getVersion() { return version; }
    public List<Long> getBuildIds() { return buildIds; }

    @Override
    public String getEntityType() { return "Release"; }

    @Override
    public String toString() {
        return "Release{id=" + getId() + ", version='" + version + "', buildIds=" + buildIds + "}";
    }
}