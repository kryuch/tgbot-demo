package ru.irlix.partners.bot.unit;

import org.joda.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.data.entity.TechnologyEntity;
import ru.irlix.partners.data.entity.VacancyEntity;
import ru.irlix.partners.data.repository.TechnologyRepository;
import ru.irlix.partners.data.repository.VacancyRepository;
import ru.irlix.partners.mapper.TechnologyEntityMapper;
import ru.irlix.partners.mapper.VacancyEntityMapper;
import ru.irlix.partners.model.Technology;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.impl.VacancyServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class VacancyServiceImplTest {

    @Mock
    private VacancyRepository vacancyRepository;

    @Mock
    private VacancyEntityMapper vacancyEntityMapper;

    @Mock
    private TechnologyEntityMapper technologyEntityMapper;

    @Mock
    private TechnologyRepository technologyRepository;

    @InjectMocks
    private VacancyServiceImpl vacancyServiceImpl;
    private Vacancy vacancy;
    private VacancyEntity vacancyEntity;
    private Technology technology;
    private TechnologyEntity technologyEntity;

    @BeforeEach
    void prepareMockObjects() {
        technology = new Technology();
        technology.setId(1L);
        technology.setName("test");

        technologyEntity = new TechnologyEntity();
        technologyEntity.setName("test");
        technologyEntity.setId(1L);

        vacancy = new Vacancy();
        vacancy.setId(1L);
        vacancy.setText("test");
        vacancy.setTechnology(technology);
        vacancy.setTitle("test");
        vacancy.setActual(true);
        vacancy.setCreatedAt(LocalDateTime.now());

        vacancyEntity = new VacancyEntity();
        vacancyEntity.setTechnology(technologyEntity);
        vacancyEntity.setTitle("test");
        vacancyEntity.setText("test");
        vacancyEntity.setId(1L);
        vacancyEntity.setActual(true);
    }

    @Test
    void getAll_ReturnsPageOfVacancies() {
        Pageable pageable = mock(Pageable.class);
        List<VacancyEntity> vacancyEntities = Arrays.asList(vacancyEntity);
        Page<VacancyEntity> vacancyEntityPage = new PageImpl<>(vacancyEntities);
        List<Vacancy> vacancies = Arrays.asList(vacancy);

        when(vacancyRepository.findAll(pageable)).thenReturn(vacancyEntityPage);
        when(vacancyEntityMapper.fromEntity(vacancyEntity)).thenReturn(vacancy);

        Page<Vacancy> result = vacancyServiceImpl.getAll(pageable);

        assertThat(result.getContent()).isEqualTo(vacancies);
    }

    @Test
    void getActual_ReturnsListOfVacancies() {
        List<VacancyEntity> vacancyEntities = Arrays.asList(vacancyEntity);
        List<Vacancy> vacancies = Arrays.asList(vacancy);

        when(vacancyRepository.findAllByActual(true)).thenReturn(vacancyEntities);
        when(vacancyEntityMapper.fromEntityList(vacancyEntities)).thenReturn(vacancies);

        List<Vacancy> result = vacancyServiceImpl.getActual();

        assertThat(result).isEqualTo(vacancies);
    }

    @Test
    void get_ReturnsVacancyById() {
        when(vacancyRepository.findById(1L)).thenReturn(Optional.of(vacancyEntity));
        when(vacancyEntityMapper.fromEntity(vacancyEntity)).thenReturn(vacancy);

        Vacancy result = vacancyServiceImpl.get(1L);

        assertThat(result).isEqualTo(vacancy);
    }

    @Test
    void testRemove_DeactivatesVacancyById() {
        when(vacancyRepository.findById(1L)).thenReturn(Optional.of(vacancyEntity));

        vacancyServiceImpl.remove(1L);

        assertThat(vacancyEntity.getActual()).isFalse();
        verify(vacancyRepository).save(vacancyEntity);
    }

    @Test
    void testRestore_ActivatesVacancyById() {
        when(vacancyRepository.findById(1L)).thenReturn(Optional.of(vacancyEntity));
        vacancyServiceImpl.restore(1L);

        assertThat(vacancyEntity.getActual()).isTrue();
        verify(vacancyRepository).save(vacancyEntity);
    }

    @Test
    void testSaveVacancy() {
        when(vacancyRepository.save(any())).thenReturn(vacancyEntity);
        when(vacancyEntityMapper.toEntity(vacancy)).thenReturn(vacancyEntity);
        when(technologyEntityMapper.toEntity(technology)).thenReturn(technologyEntity);
        when(technologyRepository.findFirstByName("test")).thenReturn(null);
        when(vacancyRepository.findById(any())).thenReturn(java.util.Optional.of(vacancyEntity));

        vacancyServiceImpl.save(vacancy);

        verify(vacancyRepository, times(1)).save(any());
        verify(technologyRepository, times(1)).save(technologyEntity);
        verify(vacancyEntityMapper, times(1)).toEntity(vacancy);
        verify(technologyEntityMapper, times(1)).toEntity(technology);
    }

    @Test
    void testCreateActualVacancy() {
        vacancy.setActual(false);

        vacancyServiceImpl.create(vacancy);

        verify(vacancyRepository, never()).save(any());
        verify(technologyRepository, never()).save(any());
        verify(vacancyEntityMapper, never()).toEntity(any());
        verify(technologyEntityMapper, never()).toEntity(any());
    }

    @Test
    void getActualByTechnologies_WithTechnologyName_ReturnsListOfVacancies() {
        List<VacancyEntity> vacancyEntities = Arrays.asList(vacancyEntity);
        List<Vacancy> vacancies = Arrays.asList(vacancy);

        when(vacancyRepository.findAllByTechnologyNameAndActual(technology.getName(), true)).thenReturn(vacancyEntities);
        when(vacancyEntityMapper.fromEntityList(vacancyEntities)).thenReturn(vacancies);

        List<Vacancy> result = vacancyServiceImpl.getActualByTechnologies(technology.getName());

        assertThat(result).isEqualTo(vacancies);
    }

    @Test
    void getActualByTechnologies_WithTechnologyId_ReturnsListOfVacancies() {
        List<VacancyEntity> vacancyEntities = Arrays.asList(vacancyEntity);
        List<Vacancy> vacancies = Arrays.asList(vacancy);

        when(vacancyRepository.findAllByTechnologyIdAndActual(1L, true)).thenReturn(vacancyEntities);
        when(vacancyEntityMapper.fromEntityList(vacancyEntities)).thenReturn(vacancies);

        List<Vacancy> result = vacancyServiceImpl.getActualByTechnologies(1L);

        assertThat(result).isEqualTo(vacancies);
    }

    @Test
    void isTechnologyInActiveVacancy_ReturnsTrue() {
        when(vacancyRepository.existsByTechnologyIdAndActualIsTrue(1L)).thenReturn(true);

        boolean result = vacancyServiceImpl.isTechnologyInActiveVacancy(1L);

        assertThat(result).isTrue();
    }

    @Test
    void isTechnologyInActiveVacancy_ReturnsFalse() {
        when(vacancyRepository.existsByTechnologyIdAndActualIsTrue(1L)).thenReturn(false);

        boolean result = vacancyServiceImpl.isTechnologyInActiveVacancy(1L);

        assertThat(result).isFalse();
    }
}
