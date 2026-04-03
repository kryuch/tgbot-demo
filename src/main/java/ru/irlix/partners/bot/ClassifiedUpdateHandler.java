package ru.irlix.partners.bot;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.irlix.partners.service.UserService;

@Service
@RequiredArgsConstructor
public class ClassifiedUpdateHandler {

    private final UserService userService;

    private final HandlersMap commandMap;

    public Answer request(ClassifiedUpdate classifiedUpdate) {
        return commandMap.execute(classifiedUpdate,
                userService.findUserByUpdate(classifiedUpdate));
    }
}