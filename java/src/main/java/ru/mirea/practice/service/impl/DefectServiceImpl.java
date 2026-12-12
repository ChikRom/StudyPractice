
package ru.mirea.practice.service.impl;

import ru.mirea.practice.entity.Defect;
import ru.mirea.practice.service.DefectService;

import java.util.Comparator;
import java.util.List;

public class DefectServiceImpl implements DefectService {
    @Override
    public int calculatePriority(Defect defect) {
        return defect.getSeverity() * 3 + defect.getFrequency() * 2 + defect.getImpact();
    }

    @Override
    public List<Defect> prioritize(List<Defect> defects) {
        defects.forEach(d -> d.setPriority(calculatePriority(d)));
        return defects.stream()
                .sorted(Comparator.comparingInt(Defect::getPriority).reversed())
                .toList();
    }
}