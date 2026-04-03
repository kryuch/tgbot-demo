package ru.irlix.partners.data.repository;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import ru.irlix.partners.data.entity.LogEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.model.statistic.ClickCommandType;
import ru.irlix.partners.model.statistic.CommandPoints;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LogRepository extends PagingAndSortingRepository<LogEntity, Long>, JpaSpecificationExecutor <LogEntity> {

    @Query("SELECT DISTINCT(l.user) " +
            "FROM LogEntity l " +
            "WHERE l.updatedAt < :fourteenDaysAgo " +
            "AND l.user.id NOT IN " +
            "   (SELECT l2.user.id FROM LogEntity l2 WHERE l2.updatedAt >= :fourteenDaysAgo) ")
    List<UserEntity> findAllByUpdatedAtAfter(@Param("fourteenDaysAgo") LocalDateTime fourteenDaysAgo);

    @Query("SELECT l FROM LogEntity l WHERE l.user.id = :userId AND l.createdAt = " +
            " (SELECT MAX(l2.createdAt) FROM LogEntity l2 WHERE l2.user.id = :userId )")
    LogEntity findLogByUserWithMaxCreatedAt(@Param("userId") Long userId);

    @Query("SELECT MIN(createdAt) from LogEntity where " +
            "((:commands) is null OR command in (:commands)) and ((:users) is null OR user.id in (:users))")
    LocalDate findFirstCreatedAtDate(
            @Param("commands") List<ClickCommandType> commands,
            @Param("users") List<Long> users
    );
    @Query("SELECT MAX(createdAt) from LogEntity where " +
            "((:commands) is null OR command in (:commands)) and ((:users) is null OR user.id in (:users))")
    LocalDate findLastCreatedAtDate(
            @Param("commands") List <ClickCommandType> commands,
            @Param("users") List <Long> users
    );

}
