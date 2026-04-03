package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.irlix.partners.data.entity.NewsEntity;
import ru.irlix.partners.model.News;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class NewsEntityMapper implements BaseEntityMapper<NewsEntity, News> {

}
