package ru.irlix.partners.data.dao;

import org.springframework.data.jpa.domain.Specification;
import ru.irlix.partners.data.entity.LogEntity;
import ru.irlix.partners.model.statistic.ClickCommandType;
import ru.irlix.partners.model.statistic.Command;
import ru.irlix.partners.model.statistic.GroupType;
import ru.irlix.partners.model.statistic.Point;

import java.time.LocalDate;
import java.util.List;

public interface StatisticDao {
    List<Command> getStatistic(Specification<LogEntity> spec);
    List<Command> getStatistic(Specification<LogEntity> spec, ClickCommandType command);
    List<Point> getCountLogsByDate(
            LocalDate startDate,
            LocalDate finishDate,
            ClickCommandType commandType,
            List <Long> users,
            GroupType groupType
    );
}
