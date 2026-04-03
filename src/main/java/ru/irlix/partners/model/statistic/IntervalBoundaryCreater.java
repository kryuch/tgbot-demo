package ru.irlix.partners.model.statistic;

import lombok.RequiredArgsConstructor;
import ru.irlix.partners.model.statistic.impl.DayIntervalBoundary;
import ru.irlix.partners.model.statistic.impl.MonthIntervalBoundary;
import ru.irlix.partners.model.statistic.impl.WeekIntervalBoundary;

import java.time.LocalDate;

@RequiredArgsConstructor
public class IntervalBoundaryCreater {

    private final LocalDate localDate;
    private final GroupType groupType;

    public IntervalBoundary create() {
        if (groupType == null)
            return new DayIntervalBoundary(localDate);

        switch (groupType) {
            case MONTH:
                return new MonthIntervalBoundary(localDate);
            case WEEK:
                return new WeekIntervalBoundary(localDate);
            default:
                return new DayIntervalBoundary(localDate);
        }
    }

}
