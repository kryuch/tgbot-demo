package ru.irlix.partners.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.irlix.partners.data.entity.TechnologyEntity;
import ru.irlix.partners.data.repository.TechnologyRepository;
import ru.irlix.partners.mapper.TechnologyEntityMapper;
import ru.irlix.partners.model.Technology;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Slf4j
@Service
@RequiredArgsConstructor
public class TechnologyService {

    private final VacancyService vacancyService;
    private final TechnologyRepository technologyRepository;
    private final TechnologyEntityMapper mapper;

    public List<Technology> getAll() {
        return StreamSupport.stream(technologyRepository.findAll().spliterator(), false)
                .map(mapper::fromEntity)
                .collect(Collectors.toList());
    }

    public List<Technology> getActual() {
        List<Technology> allTechnologies = getAll();

        return allTechnologies.stream()
                .filter(technology -> vacancyService.isTechnologyInActiveVacancy(technology.getId()))
                .collect(Collectors.toList());
    }

    public Technology findByName(String name) {
        return mapper.fromEntity(technologyRepository.findFirstByName(name));
    }

    public void save(TechnologyEntity technology) {
        technologyRepository.save(technology);
    }

}
