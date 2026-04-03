package ru.irlix.partners.model.statistic;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;
@Data
@RequiredArgsConstructor
public class Command {

    private final ClickCommandType command;
    private final String parameter;
    private final Long count;

    private List<Command> items;
    private String title;
}
