package ru.irlix.partners.data.repository;

import org.springframework.data.repository.CrudRepository;
import ru.irlix.partners.data.entity.SettingEntity;

import java.util.List;

public interface SettingRepository extends CrudRepository<SettingEntity, Long> {

    List<SettingEntity> findByCode(String code);
}
