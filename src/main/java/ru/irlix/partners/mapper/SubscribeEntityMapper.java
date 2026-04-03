package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.SubscriptionEntity;
import ru.irlix.partners.model.Subscription;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class SubscribeEntityMapper implements BaseEntityMapper<SubscriptionEntity, Subscription> {

}
