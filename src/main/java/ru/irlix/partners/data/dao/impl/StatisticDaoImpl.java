package ru.irlix.partners.data.dao.impl;

import org.keycloak.common.util.CollectionUtil;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import ru.irlix.partners.data.dao.StatisticDao;
import ru.irlix.partners.data.entity.LogEntity;
import ru.irlix.partners.data.entity.LogEntity_;
import ru.irlix.partners.data.entity.UserEntity_;
import ru.irlix.partners.model.statistic.*;

import javax.persistence.*;
import javax.persistence.criteria.*;
import javax.persistence.metamodel.Metamodel;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Repository
public class StatisticDaoImpl implements StatisticDao {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<Command> getStatistic(Specification<LogEntity> spec) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        Metamodel m = entityManager.getMetamodel();
        CriteriaQuery<Command> query = cb.createQuery(Command.class);
        Root<LogEntity> root = query.from(LogEntity.class);

        query.multiselect(
                        root.get(LogEntity_.COMMAND),
                        cb.literal(" "),
                        cb.count(root.get(LogEntity_.COMMAND))
                )
                .groupBy(root.get(LogEntity_.COMMAND))
                .orderBy(cb.desc(root.get(LogEntity_.COMMAND)));

        if (spec != null) {
            Predicate predicate = spec.toPredicate(root, query, cb);
            query.where(predicate);
        }

        TypedQuery<Command> typedQuery = entityManager.createQuery(query);
        return typedQuery.getResultList();
    }

    @Override
    public List<Command> getStatistic(Specification<LogEntity> spec, ClickCommandType command) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Command> query = cb.createQuery(Command.class);
        Root<LogEntity> root = query.from(LogEntity.class);

        query.multiselect(
                        root.get(LogEntity_.COMMAND),
                        root.get(LogEntity_.PARAMETER),
                        cb.count(root.get(LogEntity_.COMMAND))
                )
                .groupBy(List.of(root.get(LogEntity_.COMMAND), root.get(LogEntity_.PARAMETER)))
                .orderBy(cb.desc(root.get(LogEntity_.PARAMETER)));

        Predicate predicate = cb.equal(root.get(LogEntity_.COMMAND), command);
        if (spec != null) {
            predicate = cb.and(predicate, spec.toPredicate(root, query, cb));
        }
        query.where(predicate);

        TypedQuery<Command> typedQuery = entityManager.createQuery(query);
        return typedQuery.getResultList();
    }

    public List<Point> getCountLogsByDate(
            LocalDate startDate,
            LocalDate finishDate,
            ClickCommandType commandType,
            List<Long> users,
            GroupType groupType
    ) {
        List<Point> result = new ArrayList<>();

        IntervalBoundaryCreater intervalBoundaryCreater = new IntervalBoundaryCreater(startDate, groupType);
        IntervalBoundary beforeCurrentDate = intervalBoundaryCreater.create();

        do {
            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<Tuple> query = cb.createQuery(Tuple.class);
            Root<LogEntity> root = query.from(LogEntity.class);

            Predicate predicate = cb.equal(root.get(LogEntity_.COMMAND), commandType);
            if (!CollectionUtil.isEmpty(users)) {
                Expression<Long> userExpression = root.get(LogEntity_.USER).get(UserEntity_.ID);
                predicate = cb.and(predicate, userExpression.in(users));
            }

            IntervalBoundary afterCurrentDate = beforeCurrentDate.next();

            query.multiselect(cb.count(root.get(LogEntity_.ID)))
                    .where(
                            cb.between(
                                    root.get(LogEntity_.CREATED_AT),
                                    beforeCurrentDate.getFirst(),
                                    afterCurrentDate.getFirst()
                            ),
                            predicate
                            );

            TypedQuery<Tuple> typedQuery = entityManager.createQuery(query);

            List<Tuple> queryResult = typedQuery.getResultList();

            if (queryResult.size() == 0) {
                result.add(new Point(beforeCurrentDate.toString(), 0L));
            } else {
                Object[] o = queryResult.get(0).toArray();
                result.add(new Point(beforeCurrentDate.toString(), (Long) o[0]));
            }
            beforeCurrentDate = afterCurrentDate;
        }
        while (!beforeCurrentDate.isAfter(finishDate));

        return result;
    }

}
