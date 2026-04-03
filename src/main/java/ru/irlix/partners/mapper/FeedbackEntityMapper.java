package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.FeedbackEntity;
import ru.irlix.partners.model.Feedback;

@Mapper(
        componentModel = "spring",
        uses = {UserEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class FeedbackEntityMapper implements BaseEntityMapper<FeedbackEntity, Feedback> {

}
