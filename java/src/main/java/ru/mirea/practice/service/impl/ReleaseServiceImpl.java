package ru.mirea.practice.service.impl;

import ru.mirea.practice.entity.Build;
import ru.mirea.practice.entity.Defect;
import ru.mirea.practice.entity.Release;
import ru.mirea.practice.repository.Repository;
import ru.mirea.practice.service.ReleaseService;

import java.util.List;
import java.util.Optional;

public class ReleaseServiceImpl implements ReleaseService {
    private final Repository<Release> releaseRepository;

    public ReleaseServiceImpl(Repository<Release> releaseRepository) {
        this.releaseRepository = releaseRepository;
    }

    @Override
    public Optional<Release> formRelease(long releaseId, String version, List<Build> builds, List<Defect> defects) {
        List<Build> tested = builds.stream()
                .filter(b -> "tested".equals(b.getStatus()))
                .toList();
        if (tested.isEmpty()) return Optional.empty();

        boolean hasCritical = defects.stream()
                .anyMatch(d -> d.getSeverity() >= 4 && "open".equals(d.getStatus()));
        if (hasCritical) return Optional.empty();

        Release release = new Release(releaseId, version,
                tested.stream().map(Build::getId).toList());
        releaseRepository.save(release);
        return Optional.of(release);
    }
}