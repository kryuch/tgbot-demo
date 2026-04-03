package ru.irlix.partners.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.model.Message;
import ru.irlix.partners.model.Vacancy;

import java.util.List;

public interface VacancyService {

    List<Vacancy> getAll();

    Page<Vacancy> getAll(Pageable pageable);

    List<Vacancy> getActual();

    Vacancy get(Long id);

    void remove(Long id);

    void restore(Long id);

    void save(Vacancy vacancy);

    void create(Vacancy vacancy);

    List<Vacancy> getActualByTechnologies(String technologyName);

    List<Vacancy> getActualByTechnologies(Long technologyId);

    boolean isTechnologyInActiveVacancy(Long id);

    List <Message> getForSend();

}
