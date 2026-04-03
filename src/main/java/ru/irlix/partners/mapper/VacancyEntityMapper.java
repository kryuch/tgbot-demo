package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.VacancyEntity;
import ru.irlix.partners.model.Vacancy;

@Mapper(
        componentModel = "spring",
        uses = {StateEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class VacancyEntityMapper implements BaseEntityMapper<VacancyEntity, Vacancy> {

}
