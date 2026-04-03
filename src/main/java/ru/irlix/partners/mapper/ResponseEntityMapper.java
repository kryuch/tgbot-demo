package ru.irlix.partners.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import ru.irlix.partners.data.entity.ResponseEntity;
import ru.irlix.partners.model.Response;

@Mapper(
        componentModel = "spring",
        uses = {UserEntityMapper.class, VacancyEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class ResponseEntityMapper implements BaseEntityMapper<ResponseEntity, Response> {
}
