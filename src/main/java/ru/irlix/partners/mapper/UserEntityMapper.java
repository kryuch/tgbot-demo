package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.model.User;

@Mapper(
        componentModel = "spring",
        uses = {StateEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class UserEntityMapper implements BaseEntityMapper<UserEntity, User> {
    @Mapping(target = "comebackFlag", source = "comebackFlag")
    public abstract UserEntity toEntity(User user);

    @Mapping(target = "comebackFlag", source = "comebackFlag")
    public abstract User fromEntity(UserEntity userEntity);
}
