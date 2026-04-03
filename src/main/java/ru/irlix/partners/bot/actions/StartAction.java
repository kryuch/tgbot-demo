package ru.irlix.partners.bot.actions;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.UserService;

@Component
@RequiredArgsConstructor
public class StartAction implements Command {

    private final UserService userService;

    @Override
    public Class handler() {
        return ChatMemberHandler.class;
    }

    @Override
    public Object getFindBy() {
        return "member";
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        user.getState().setRegValue(RegisterStateValue.REGISTER_OPENED);
        userService.update(user);
        return new SendMessageBuilder().chatId(update.getUserId()).message("Добро пожаловать в чатбот!").build();
    }
}