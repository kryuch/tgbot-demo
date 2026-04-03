package ru.irlix.partners.bot.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.irlix.partners.data.entity.StateEntity;
import ru.irlix.partners.data.repository.StateRepository;
import ru.irlix.partners.mapper.StateEntityMapper;
import ru.irlix.partners.model.State;
import ru.irlix.partners.service.impl.StateServiceImpl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;
import static ru.irlix.partners.model.RegisterStateValue.REGISTER_SUCCESS;

@ExtendWith(MockitoExtension.class)
public class StateServiceImplTest {

    @Mock
    private StateRepository stateRepository;

    @Mock
    private StateEntityMapper stateEntityMapper;

    @InjectMocks
    private StateServiceImpl stateService;

    private State state;
    private StateEntity stateEntity;

    @BeforeEach
    public void prepareMockObjects() {
        state = new State();
        state.setId(1L);
        state.setRegValue(REGISTER_SUCCESS);
        state.setValue("test");
        state.setParam("test1");

        stateEntity = new StateEntity();
        stateEntity.setId(1L);
        stateEntity.setRegValue(REGISTER_SUCCESS);
        stateEntity.setValue("test");
        stateEntity.setParam("test1");
    }

    @Test
    public void testGetAll() {
        List<StateEntity> stateEntities = Collections.singletonList(stateEntity);

        when(stateRepository.findAll()).thenReturn(stateEntities);
        when(stateEntityMapper.fromEntityList(stateEntities)).thenReturn(Collections.singletonList(state));

        List<State> result = stateService.getAll();

        assertThat(result.size()).isEqualTo(1);
        assertThat(result.get(0)).isEqualTo(state);
    }

    @Test
    public void testGet() {
        when(stateRepository.findById(1L)).thenReturn(Optional.of(stateEntity));
        when(stateEntityMapper.fromEntity(stateEntity)).thenReturn(state);

        State result = stateService.get(1L);

        assertThat(result).isEqualTo(state);
    }

    @Test
    public void testSave() {
        when(stateEntityMapper.toEntity(state)).thenReturn(stateEntity);

        stateService.save(state);

        verify(stateEntityMapper, times(1)).toEntity(state);
        verify(stateRepository, times(1)).save(stateEntity);
    }

    @Test
    public void testRemove() {
        stateService.remove(1L);

        verify(stateRepository, times(1)).deleteById(1L);
    }
}
