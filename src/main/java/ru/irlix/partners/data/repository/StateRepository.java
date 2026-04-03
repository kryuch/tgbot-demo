package ru.irlix.partners.data.repository;

import org.springframework.data.repository.CrudRepository;
import ru.irlix.partners.data.entity.StateEntity;

public interface StateRepository extends CrudRepository<StateEntity, Long> {
}
