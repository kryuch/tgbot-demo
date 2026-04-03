package ru.irlix.partners.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.model.statistic.*;
import ru.irlix.partners.model.User;

import java.util.List;

public interface LogService {

    Page<Log> getAll(Filter filter, Pageable pageable);
    void add(ClickCommandType commandValue, String parameter, User user);
    void updateLastItemParameter(String parameter, User user);
    List<Command> getCommandStatistic(Filter filter);
    List <CommandPoints> getPoints(Filter filter);

}
