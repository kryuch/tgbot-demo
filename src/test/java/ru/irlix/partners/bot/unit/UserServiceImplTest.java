package ru.irlix.partners.bot.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.telegram.telegrambots.meta.api.objects.Update;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.util.DefaultGenerator;
import ru.irlix.partners.data.entity.StateEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.repository.UserRepository;
import ru.irlix.partners.mapper.UserEntityMapper;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.State;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.impl.UserServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;
import static ru.irlix.partners.model.RegisterStateValue.REGISTER_SUCCESS;
import static ru.irlix.partners.model.RegisterStateValue.WAIT_EMAIL;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserEntityMapper userEntityMapper;

    @InjectMocks
    private UserServiceImpl userServiceImpl;
    private UserEntity userEntity1;
    private UserEntity userEntity;
    private DefaultGenerator defaultGenerator = new DefaultGenerator();
    private User modelUser;
    private User modelUser1;
    private StateEntity stateEntity;
    private StateEntity stateEntity1;
    private State state;
    private State state1;
    private RegisterStateValue registerStateValue;

    @BeforeEach
    public void prepareMockObjects() {

        stateEntity = new StateEntity();
        stateEntity.setParam("test");
        stateEntity.setRegValue(registerStateValue);
        stateEntity.setId(1L);
        stateEntity.setValue("test");

        stateEntity1 = new StateEntity();
        stateEntity1.setParam("test1");
        stateEntity1.setRegValue(registerStateValue);
        stateEntity1.setId(2L);
        stateEntity1.setValue("test1");

        state = new State();
        state.setRegValue(registerStateValue);
        state.setValue("test");
        state.setParam("test");
        state.setId(1L);

        state1 = new State();
        state1.setRegValue(WAIT_EMAIL);
        state1.setValue("test1");
        state1.setParam("test1");
        state1.setId(2L);

        //user модель - то есть который мы создавали.
        modelUser = new User();
        modelUser.setFirstname("danil");
        modelUser.setId(1L);
        modelUser.setState(state);
        modelUser.setUsername("@Panfilove26");
        modelUser.setLastname("Panfilov");
        modelUser.setTelegramId(1231243543112L);

        //user модель - то есть который мы создавали.
        modelUser1 = new User();
        modelUser1.setFirstname("danil1");
        modelUser1.setId(2L);
        modelUser1.setState(state);
        modelUser1.setUsername("@Panfilove261");
        modelUser1.setLastname("Panfilov1");
        modelUser1.setTelegramId(12312435431121L);

        registerStateValue = REGISTER_SUCCESS;

        userEntity = defaultGenerator.getDefaultUserEntity();
        userEntity.setState(stateEntity);

        userEntity1 = new UserEntity();
        userEntity1.setId(2L);
        userEntity1.setFirstname("Danil1");
        userEntity1.setLastname("Panfilov1");
        userEntity1.setOrganisation("asdfw1");
        userEntity1.setTelegramId(12312435431121L);
        userEntity1.setUsername("@Panfilove261");
        userEntity1.setEmail("asd1f@mail.ru");
        userEntity1.setPermissions(1L);
        userEntity1.setState(stateEntity1);

    }

    @Test
    void testFindUserByUpdate() {
        ClassifiedUpdate classifiedUpdate = mock(ClassifiedUpdate.class);

        when(userRepository.findByTelegramId(classifiedUpdate.getUserId())).thenReturn(userEntity);
        when(userEntityMapper.fromEntity(userEntity)).thenReturn(modelUser);

        User resultUser = userServiceImpl.findUserByUpdate(classifiedUpdate);

        assertThat(resultUser).isNotNull();
        assertThat(resultUser.getFirstname()).isEqualTo("danil");
        assertThat(resultUser.getUsername()).isEqualTo("@Panfilove26");
        assertThat(resultUser.getLastname()).isEqualTo("Panfilov");
        assertThat(resultUser.getName()).isEqualTo("danil Panfilov (@Panfilove26)");

    }

    @Test
    void testUpdate() {
        when(userEntityMapper.fromEntity(userEntity)).thenReturn(modelUser);
        when(userEntityMapper.toEntity(modelUser)).thenReturn(userEntity);
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        doReturn(userEntity).when(userRepository).save(any(UserEntity.class));

        User result = userServiceImpl.update(modelUser);

        verify(userEntityMapper, times(1)).toEntity(modelUser);
        verify(userRepository, times(1)).save(userEntity);
        assertThat(result).isEqualTo(modelUser);
    }


    @Test
    void testChangeState_withStringValue() {

        when(userRepository.findByTelegramId(1231243543112L)).thenReturn(userEntity);

        userServiceImpl.changeState(modelUser, "INACTIVE");

        verify(userRepository, times(1)).save(userEntity);
        assertThat(userEntity.getState().getValue()).isEqualTo("INACTIVE");
    }

    @Test
    void testChangeState_withRegisterStateValue() {

        when(userRepository.findByTelegramId(1231243543112L)).thenReturn(userEntity);

        userServiceImpl.changeState(modelUser, "ACTIVE", RegisterStateValue.REGISTER_OPENED);

        verify(userRepository, times(1)).save(userEntity);
        assertThat(userEntity.getState().getValue()).isEqualTo("ACTIVE");
        assertThat(userEntity.getState().getRegValue()).isEqualTo(RegisterStateValue.REGISTER_OPENED);
    }

    @Test
    void testChangeState_withoutRegisterStateValue() {

        when(userRepository.findByTelegramId(1231243543112L)).thenReturn(userEntity);

        userServiceImpl.changeState(modelUser, "ACTIVE");

        verify(userRepository, times(1)).save(userEntity);
        assertThat(userEntity.getState().getValue()).isEqualTo("ACTIVE");

    }

    @Test
    void testGetAll() {
        List<UserEntity> usersList = Arrays.asList(userEntity, userEntity1);
        Page<UserEntity> usersPage = new PageImpl<>(usersList);

        Mockito.lenient().when(userRepository.findAll(any(Pageable.class))).thenReturn(usersPage);
        Mockito.lenient().when(userEntityMapper.fromEntityList(usersList)).thenReturn(Arrays.asList(modelUser, modelUser1));

        Page<User> result = userServiceImpl.getAll(usersPage.getPageable());

        assertThat(result.getContent().size()).isEqualTo(2);

    }

    @Test
    void testGet() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        when(userEntityMapper.fromEntity(userEntity)).thenReturn(modelUser);

        User result = userServiceImpl.get(1L);

        assertThat(result).isEqualTo(modelUser);
    }
}
