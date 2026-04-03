package ru.irlix.partners.data.repository;

import org.springframework.data.repository.CrudRepository;
import ru.irlix.partners.data.entity.TagsEntity;

public interface TagsRepository extends CrudRepository<TagsEntity, Long> {
}
