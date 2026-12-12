
package ru.mirea.practice.service;

import ru.mirea.practice.entity.Build;
import ru.mirea.practice.entity.Defect;
import ru.mirea.practice.entity.Release;
import java.util.List;
import java.util.Optional;

public interface ReleaseService {
    Optional<Release> formRelease(long releaseId, String version, List<Build> builds, List<Defect> defects);
}