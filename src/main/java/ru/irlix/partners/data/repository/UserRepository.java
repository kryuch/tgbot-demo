package ru.irlix.partners.data.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import ru.irlix.partners.data.entity.UserEntity;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Repository
public interface UserRepository extends PagingAndSortingRepository<UserEntity, Long> {

    UserEntity findByTelegramId(Long id);
    Page<UserEntity> findAll(Pageable pageable);
    @Query(
            value = "SELECT ut.* FROM users as ut left join state as st on st.id=ut.state_id and st.reg_value=:state",
            nativeQuery = true
    )
    List<UserEntity> getAllByState(String state);

}
