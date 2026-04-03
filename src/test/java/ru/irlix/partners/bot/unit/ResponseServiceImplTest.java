package ru.irlix.partners.bot.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.bot.util.DefaultGenerator;
import ru.irlix.partners.data.entity.ResponseEntity;
import ru.irlix.partners.data.entity.TechnologyEntity;
import ru.irlix.partners.data.entity.VacancyEntity;
import ru.irlix.partners.data.repository.ResponseRepository;
import ru.irlix.partners.mapper.ResponseEntityMapper;
import ru.irlix.partners.model.Response;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.impl.ResponseServiceImpl;

import java.util.Collections;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ResponseServiceImplTest {

    @Mock
    private ResponseRepository responseRepository;

    @Mock
    private ResponseEntityMapper responseEntityMapper;

    @InjectMocks
    private ResponseServiceImpl responseService;
    private DefaultGenerator defaultGenerator = new DefaultGenerator();

    private Response response;
    private ResponseEntity responseEntity;

    @BeforeEach
    public void prepareMockObjects() {

        ru.irlix.partners.model.User user = new User();
        user.setId(1L);

        Vacancy vacancy = new Vacancy();
        vacancy.setId(1L);

        TechnologyEntity technologyEntity = new TechnologyEntity();
        technologyEntity.setId(1L);
        technologyEntity.setName("test");

        VacancyEntity vacancyEntity = new VacancyEntity();
        vacancyEntity.setText("text");
        vacancyEntity.setTitle("asdw");
        vacancyEntity.setTechnology(technologyEntity);

        response = new Response();
        response.setActual(true);
        response.setId(1L);
        response.setRate(1);
        response.setUser(user);
        response.setCvUrl("asdwwe");
        response.setVacancy(vacancy);

        responseEntity = new ResponseEntity();
        responseEntity.setCvUrl("asdwwe");
        responseEntity.setUser(defaultGenerator.getDefaultUserEntity());
        responseEntity.setRate(1);
        responseEntity.setVacancy(vacancyEntity);

    }

    @Test
    public void testGetAll() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<ResponseEntity> responseEntities = new PageImpl<>(Collections.singletonList(responseEntity));

        when(responseRepository.findAll(pageable)).thenReturn(responseEntities);
        when(responseEntityMapper.fromEntity(responseEntity)).thenReturn(response);

        Page<Response> result = responseService.getAll(pageable);

        assertThat(result.getContent().size()).isEqualTo(1);
        assertThat(result.getContent().get(0)).isEqualTo(response);
    }

    @Test
    public void testSave() {
        when(responseEntityMapper.toEntity(response)).thenReturn(responseEntity);
        when(responseRepository.save(responseEntity)).thenReturn(responseEntity);

        when(responseEntityMapper.fromEntity(responseEntity)).thenReturn(response);

        Response savedResponse = responseService.save(response);

        verify(responseEntityMapper, times(1)).toEntity(response);
        verify(responseRepository, times(1)).save(responseEntity);
        assertThat(savedResponse).isEqualTo(response);
    }
}