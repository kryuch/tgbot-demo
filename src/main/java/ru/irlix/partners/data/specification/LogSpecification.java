package ru.irlix.partners.data.specification;

import org.springframework.data.jpa.domain.Specification;
import ru.irlix.partners.data.entity.LogEntity;
import ru.irlix.partners.model.statistic.ClickCommandType;
import ru.irlix.partners.util.DateTimeUtil;

import javax.persistence.criteria.Expression;
import java.util.List;

public class LogSpecification {

    public static Specification<LogEntity> byCommand(List<ClickCommandType> commands) {
        return (root, query, cb) -> {
            Expression<Integer> userIdExpression = root.get("command");
            return userIdExpression.in(commands);
        };
    }

    public static Specification<LogEntity> byUser(List<Long> userIds) {
        return (root, query, cb) -> {
            Expression<Integer> userIdExpression = root.get("user").get("id");
            return userIdExpression.in(userIds.toArray(new Long[0]));
        };
    }

    public static Specification<LogEntity> fromDate(String startDate) {
        return (root, query, cb) -> {
            return cb.greaterThanOrEqualTo(root.get("createdAt"), DateTimeUtil.strToLdt(startDate));
        };
    }

    public static Specification<LogEntity> toDate(String startDate) {
        return (root, query, cb) -> {
            return cb.lessThanOrEqualTo(root.get("createdAt"), DateTimeUtil.strToLdt(startDate));
        };
    }
}
