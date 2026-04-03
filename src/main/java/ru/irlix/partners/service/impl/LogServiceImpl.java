package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.keycloak.common.util.CollectionUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import ru.irlix.partners.data.entity.LogEntity;
import ru.irlix.partners.data.entity.TechnologyEntity;
import ru.irlix.partners.data.dao.StatisticDao;
import ru.irlix.partners.data.repository.LogRepository;
import ru.irlix.partners.data.repository.TechnologyRepository;
import ru.irlix.partners.data.repository.VacancyRepository;
import ru.irlix.partners.data.specification.LogSpecification;
import ru.irlix.partners.mapper.LogEntityMapper;
import ru.irlix.partners.mapper.UserEntityMapper;
import ru.irlix.partners.model.statistic.*;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.LogService;
import ru.irlix.partners.util.DateTimeUtil;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

import static java.time.temporal.TemporalAdjusters.firstDayOfYear;
import static java.time.temporal.TemporalAdjusters.lastDayOfYear;

@Service
@RequiredArgsConstructor
public class LogServiceImpl implements LogService {

    private final LogEntityMapper logEntityMapper;
    private final LogRepository logRepository;
    private final StatisticDao statisticDao;
    private final UserEntityMapper userEntityMapper;
    private final VacancyRepository vacancyRepository;
    private final TechnologyRepository technologyRepository;

    @Override
    public Page<Log> getAll(Filter filter, Pageable pageable) {
        Specification<LogEntity> specification = createSpecification(filter);
        if (filter != null) {
            if (CollectionUtil.isNotEmpty(filter.getCommands())) {
                specification = LogSpecification.byCommand(filter.getCommands());
            }
        }
        return new PageImpl<>(logRepository.findAll(specification, pageable)
                .stream()
                .map(logEntityMapper::fromEntity)
                .toList());
    }

    @Override
    public void add(ClickCommandType commandValue, String parameter, User user) {
        LogEntity logEntity = new LogEntity();
        logEntity.setCommand(commandValue);
        logEntity.setParameter(parameter);
        logEntity.setCreatedAt(LocalDateTime.now());
        logEntity.setUser(userEntityMapper.toEntity(user));
        logRepository.save(logEntity);
    }

    @Override
    public void updateLastItemParameter(String parameter, User user) {
        LogEntity logEntity = logRepository.findLogByUserWithMaxCreatedAt(user.getId());
        logEntity.setParameter(parameter);
        logRepository.save(logEntity);
    }

    @Override
    public List<Command> getCommandStatistic(Filter filter) {
        Specification<LogEntity> specification = createSpecification(filter);
        return statisticDao.getStatistic(specification).stream()
                .peek(item -> {
                    List<Command> commands = statisticDao.getStatistic(specification, item.getCommand());
                    Set<String> params =
                            commands.stream().map(Command::getParameter).collect(Collectors.toSet());
                    HashMap<String, String> parameterTitles = new HashMap<>();

                    if (item.getCommand().equals(ClickCommandType.VACANCY) || item.getCommand().equals(ClickCommandType.VACANCY_CV)) {
                        parameterTitles = createVacancyTitles(params);
                    }

                    if (item.getCommand().equals(ClickCommandType.TECHNOLOGY_VACANCIES) || item.getCommand().equals(ClickCommandType.SUBSCRIBE)) {
                        parameterTitles = createTechnologyTitles(params);
                    }

                    HashMap<String, String> finalParameterTitles = parameterTitles;
                    item.setItems(
                            commands.stream().filter(i -> !i.getParameter().isEmpty())
                                    .peek(i -> i.setTitle(finalParameterTitles.get(i.getParameter())))
                                    .toList()
                    );
                }).toList();
    }

    @Override
    public List<CommandPoints> getPoints(Filter filter) {

        if (CollectionUtil.isEmpty(filter.getCommands())) {
            filter.setCommands(null);
        }
        if (CollectionUtil.isEmpty(filter.getUsers())) {
            filter.setUsers(null);
        }

        LocalDate startDate =
                (StringUtils.isBlank(filter.getStartDate()))
                        ? logRepository.findFirstCreatedAtDate(filter.getCommands(), filter.getUsers())
                        : DateTimeUtil.strToLd(filter.getStartDate());

        LocalDate finishDate =
                (StringUtils.isBlank(filter.getFinishDate()))
                        ? logRepository.findLastCreatedAtDate(filter.getCommands(), filter.getUsers())
                        : DateTimeUtil.strToLd(filter.getFinishDate());

        return
                ((CollectionUtil.isEmpty(filter.getCommands())) ? List.of(ClickCommandType.values()) : filter.getCommands())
                        .stream()
                        .map(command ->
                                new CommandPoints(
                                        command,
                                        statisticDao.getCountLogsByDate(
                                                startDate,
                                                finishDate,
                                                command,
                                                filter.getUsers(),
                                                filter.getGroupType()
                                        )
                                )
                        )
                        .toList();
    }

    private HashMap<String, String> createVacancyTitles(Set<String> params) {
        return StreamSupport.stream(
                vacancyRepository.findAllById(
                        params.stream().map(Long::parseLong).collect(Collectors.toSet())
                ).spliterator(),
                false
        ).collect(Collectors.toMap(
                i -> String.valueOf(i.getId()),
                i -> i.getTitle(),
                (v1, v2) -> v1,
                HashMap::new
        ));
    }

    private HashMap<String, String> createTechnologyTitles(Set<String> params) {
        return StreamSupport.stream(
                technologyRepository.findAllById(
                        params.stream().map(Long::parseLong).collect(Collectors.toSet())
                ).spliterator(),
                false
        ).collect(Collectors.toMap(
                i -> String.valueOf(i.getId()),
                TechnologyEntity::getName,
                (v1, v2) -> v1,
                HashMap::new
        ));
    }

    private Specification<LogEntity> createSpecification(Filter filter) {
        Specification<LogEntity> specification = null;
        if (filter != null) {
            if (CollectionUtil.isNotEmpty(filter.getUsers())) {
                specification = LogSpecification.byUser(filter.getUsers()).and(specification);
            }
            if (filter.getStartDate() != null && !filter.getStartDate().isEmpty()) {
                specification = LogSpecification.fromDate(filter.getStartDate()).and(specification);
            }
            if (filter.getFinishDate() != null && !filter.getFinishDate().isEmpty()) {
                specification = LogSpecification.toDate(filter.getFinishDate()).and(specification);
            }
        }
        return specification;
    }
}
