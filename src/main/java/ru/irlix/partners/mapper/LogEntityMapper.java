package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.LogEntity;
import ru.irlix.partners.model.statistic.Log;

@Mapper(
        componentModel = "spring",
        uses = {UserEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class LogEntityMapper implements BaseEntityMapper<LogEntity, Log> {
}
