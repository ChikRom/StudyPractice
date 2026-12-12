
package ru.mirea.practice.service;

import ru.mirea.practice.entity.Defect;
import java.util.List;

public interface DefectService {
    int calculatePriority(Defect defect);
    List<Defect> prioritize(List<Defect> defects);
}