package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.TechnologyEntity;
import ru.irlix.partners.model.Technology;

@Mapper(
        componentModel = "spring",
        uses = {StateEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class TechnologyEntityMapper implements BaseEntityMapper<TechnologyEntity, Technology> {

}
