package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.SettingEntity;
import ru.irlix.partners.model.Setting;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class SettingEntityMapper implements BaseEntityMapper<SettingEntity, Setting> {
}
