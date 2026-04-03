package ru.irlix.partners.model.statistic.impl;

import ru.irlix.partners.model.statistic.IntervalBoundary;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class WeekIntervalBoundary extends AbstractIntervalBoundary  implements IntervalBoundary {

    private final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public WeekIntervalBoundary(LocalDate localDate) {
        this.localDate = localDate.with(DayOfWeek.MONDAY);
    }

    @Override
    public IntervalBoundary next() {
        return new WeekIntervalBoundary(localDate.plusWeeks(1));
    }

    public String toString() {
        return localDate.format(dateFormat) + "-" + localDate.plusWeeks(1).format(dateFormat);
    }
}
