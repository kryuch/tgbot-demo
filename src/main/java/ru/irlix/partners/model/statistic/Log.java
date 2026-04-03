package ru.irlix.partners.model.statistic;

import lombok.Data;
import ru.irlix.partners.model.BaseModel;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.statistic.ClickCommandType;

@Data
public class Log extends BaseModel {

    private User user;
    private ClickCommandType command;
    private String parameter;

}
