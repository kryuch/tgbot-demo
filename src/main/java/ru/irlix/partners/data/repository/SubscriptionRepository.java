package ru.irlix.partners.data.repository;

import org.springframework.data.repository.CrudRepository;
import ru.irlix.partners.data.entity.SubscriptionEntity;

import java.util.List;
import java.util.Optional;


public interface SubscriptionRepository extends CrudRepository<SubscriptionEntity, Long> {

    Optional<SubscriptionEntity> findByTechnologyIdAndUserId(Long technologyId, Long userId);

    List<SubscriptionEntity> findAllByUserId(Long userId);

}
