package ru.irlix.partners.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;

import java.util.List;

public interface UserService {

    User findUserByUpdate(ClassifiedUpdate classifiedUpdate);

    User update(User user);

    void changeState(User user, String state, String param);

    void changeState(User user, String state, RegisterStateValue newState);

    void changeState(User user, String state);

    Page<User> getAll(Pageable pageable);
    List<User> getAll();
    User get(Long id);
}