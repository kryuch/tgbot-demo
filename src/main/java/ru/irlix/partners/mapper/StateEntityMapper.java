package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.StateEntity;
import ru.irlix.partners.model.State;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class StateEntityMapper implements BaseEntityMapper<StateEntity, State> {

}
