package ru.irlix.partners.model.statistic.impl;

import ru.irlix.partners.model.statistic.IntervalBoundary;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DayIntervalBoundary extends AbstractIntervalBoundary implements IntervalBoundary {

    private final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public DayIntervalBoundary(LocalDate localDate) {
        this.localDate = localDate;
    }

    @Override
    public IntervalBoundary next() {
        return new DayIntervalBoundary(localDate.plusDays(1));
    }

    public String toString() {
        return localDate.format(dateFormat);
    }
}
