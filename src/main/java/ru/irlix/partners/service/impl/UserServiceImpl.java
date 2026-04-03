package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.data.entity.StateEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.repository.UserRepository;
import ru.irlix.partners.mapper.UserEntityMapper;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.UserService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserEntityMapper userMapper;

    @Override
    @Transactional
    public User findUserByUpdate(ClassifiedUpdate classifiedUpdate) {

        if (userRepository.findByTelegramId(classifiedUpdate.getUserId()) != null) {
            UserEntity user = userRepository.findByTelegramId(classifiedUpdate.getUserId());

            if (user.getUsername() == null && classifiedUpdate.getUserName() != null) {
                user.setUsername(classifiedUpdate.getUserName());
            }

            if (user.getUsername() != null && !user.getUsername().equals(classifiedUpdate.getUserName())) {
                user.setUsername(classifiedUpdate.getUserName());
            }

            if (user.getFirstname() == null && classifiedUpdate.getName() != null) {
                user.setFirstname(classifiedUpdate.getName());
            }
            return userMapper.fromEntity(user);
        }
        try {
            UserEntity user = new UserEntity();
            user.setFirstname(classifiedUpdate.getName());
            user.setPermissions(0L);
            user.setTelegramId(classifiedUpdate.getUserId());
            user.setUsername(classifiedUpdate.getUserName());

            StateEntity state = new StateEntity();
            state.setRegValue(RegisterStateValue.REGISTER_OPENED);

            user.setState(state);
            userRepository.save(user);

            return userMapper.fromEntity(user);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    @Transactional
    public User update(User user) {
        User oldValue = get(user.getId());
        user.setCreatedAt(oldValue.getCreatedAt());
        user.setActual(oldValue.getActual());
        user.setTelegramId(oldValue.getTelegramId());

        return userMapper.fromEntity(userRepository.save(userMapper.toEntity(user)));
    }

    @Override
    @Transactional
    public void changeState(User user, String state, String param) {
        UserEntity userEntity = userRepository.findByTelegramId(user.getTelegramId());
        userEntity.getState().setValue(state);
        userEntity.getState().setParam(param);
        userRepository.save(userEntity);
    }

    @Override
    @Transactional
    public void changeState(User user, String state, RegisterStateValue newState) {
        UserEntity userEntity = userRepository.findByTelegramId(user.getTelegramId());
        userEntity.getState().setValue(state);
        userEntity.getState().setRegValue(newState);
        userRepository.save(userEntity);
    }

    @Override
    @Transactional
    public void changeState(User user, String state) {
        UserEntity userEntity = userRepository.findByTelegramId(user.getTelegramId());
        Hibernate.initialize(userEntity.getState());
        userEntity.getState().setValue(state);
        userRepository.save(userEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> getAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::fromEntity);
    }

    @Override
    public List<User> getAll() {
        return userMapper.fromEntityList(Streamable.of(userRepository.findAll()).toList());
    }

    @Override
    @Transactional(readOnly = true)
    public User get(Long id) {
        return userMapper.fromEntity(userRepository.findById(id).orElse(new UserEntity()));
    }
}
