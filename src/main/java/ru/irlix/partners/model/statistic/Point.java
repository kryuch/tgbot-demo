package ru.irlix.partners.model.statistic;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Point {

    private final String label;
    private final Long y;
}
