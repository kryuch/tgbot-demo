package ru.irlix.partners.model.statistic;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface IntervalBoundary {

    LocalDateTime getFirst();

    IntervalBoundary next();

    Boolean isAfter(LocalDate localDate);
}
