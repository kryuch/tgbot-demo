package ru.irlix.partners.model.statistic;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@Getter
public class CommandPoints {

    private final ClickCommandType clickCommandType;
    private final List<Point> values;

    public String getDescription() {
        return clickCommandType.getDescription();
    }
}
