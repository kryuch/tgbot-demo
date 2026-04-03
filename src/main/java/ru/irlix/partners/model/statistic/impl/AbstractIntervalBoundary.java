package ru.irlix.partners.model.statistic.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AbstractIntervalBoundary {

    protected LocalDate localDate;

    public LocalDateTime getFirst() {
        return localDate.atStartOfDay();
    }

    public Boolean isAfter(LocalDate localDate) {
        return this.localDate.isAfter(localDate);
    }
}
