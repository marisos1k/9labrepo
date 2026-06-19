package com.company.lab9fin.app;

import com.company.lab9fin.entity.Tourist;
import com.company.lab9fin.entity.ResortBase;
import io.jmix.core.DataManager;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class Methods {

    private final DataManager dataManager;

    public Methods(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    // 1.1 Количество туристов
    public long getTouristsCount() {
        return dataManager.loadValue("select count(t) from Tourist t", Long.class)
                .one();
    }

    // 1.2 Среднее количество посещённых маршрутов
    public Double getAverageVisitedCountJpql() {
        return dataManager.loadValue("select avg(t.visitedCount) from Tourist t", Double.class)
                .one();
    }

    // 1.3 Сумма всех посещённых маршрутов
    public Long getSumVisitedCountJpql() {
        return dataManager.loadValue("select sum(t.visitedCount) from Tourist t", Long.class)
                .one();
    }

    public Integer getMaxVisitedCountJava() {
        List<Tourist> tourists = dataManager.load(Tourist.class)
                .all()
                .list();
        return tourists.stream()
                .mapToInt(Tourist::getVisitedCount)
                .max()
                .orElse(0);
    }

    // 3. Получение туриста по ID
    public Tourist getTouristById(UUID id) {
        return dataManager.load(Tourist.class)
                .id(id)
                .optional()
                .orElse(null);
    }

    // 4. Получение списка туристов по ID базы отдыха
    public List<Tourist> getTouristsByBase(UUID baseId) {
        return dataManager.load(Tourist.class)
                .query("select t from Tourist t where t.resortBase.id = :baseId")
                .parameter("baseId", baseId)
                .list();
    }
}