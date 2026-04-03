package ru.irlix.partners.model.statistic;

import lombok.Data;

import java.util.List;

@Data
public class Filter {

    List<ClickCommandType> commands;
    List<Long> users;
    String startDate;
    String finishDate;
    GroupType groupType;
}
