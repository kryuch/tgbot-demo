package ru.irlix.partners.data.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import ru.irlix.partners.data.entity.ResponseEntity;

public interface ResponseRepository extends PagingAndSortingRepository<ResponseEntity, Long> {

    Page<ResponseEntity> findAll(Pageable pageable);


    ResponseEntity findFirstByUserIdOrderByCreatedAtDesc(Long userId);
}
