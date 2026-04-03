package ru.irlix.partners.data.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import ru.irlix.partners.data.entity.FeedbackEntity;

@Repository
public interface FeedbackRepository extends PagingAndSortingRepository<FeedbackEntity, Long> {
}
