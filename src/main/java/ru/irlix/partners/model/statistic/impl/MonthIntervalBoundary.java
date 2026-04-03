package ru.irlix.partners.model.statistic.impl;

import ru.irlix.partners.model.statistic.IntervalBoundary;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MonthIntervalBoundary extends AbstractIntervalBoundary implements IntervalBoundary {

    private final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MM.yyyy");

    public MonthIntervalBoundary(LocalDate localDate) {
        this.localDate = localDate.withDayOfMonth(1);
    }

    @Override
    public IntervalBoundary next() {
        return new MonthIntervalBoundary(localDate.plusMonths(1));
    }

    public String toString() {
        return localDate.format(DateTimeFormatter.ofPattern("MM.yyyy"));
    }
}
