package ru.irlix.partners.data.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.irlix.partners.data.entity.TechnologyEntity;

@Repository
public interface TechnologyRepository extends CrudRepository<TechnologyEntity, Long> {

    TechnologyEntity findFirstByName(String name);
}
