package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.TagsEntity;
import ru.irlix.partners.model.Tags;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class TagsEntityMapper implements BaseEntityMapper<TagsEntity, Tags> {

}
