package ru.irlix.partners.data.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import ru.irlix.partners.data.entity.NewsEntity;
import ru.irlix.partners.data.entity.VacancyEntity;

import java.util.List;

@Repository
public interface VacancyRepository extends PagingAndSortingRepository<VacancyEntity, Long> {

    List<VacancyEntity> findAllByActual(boolean actual);

    Page<VacancyEntity> findAll(Pageable pageable);

    List<VacancyEntity> findAllByTechnologyNameAndActual(String technologyName, boolean actual);

    List<VacancyEntity> findAllByTechnologyIdAndActual(Long technologyId, boolean actual);

    boolean existsByTechnologyIdAndActualIsTrue(Long technologyId);

    List<VacancyEntity> findByStatus(Integer status);

}
