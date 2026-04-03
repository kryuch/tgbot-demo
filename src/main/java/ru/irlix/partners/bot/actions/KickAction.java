package ru.irlix.partners.bot.actions;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.UserService;

import static ru.irlix.partners.bot.constants.Const.KICKED;

@Slf4j
@Component
@RequiredArgsConstructor
public class KickAction implements Command {

    private final UserService userService;

    @Override
    public Class handler() {
        return ChatMemberHandler.class;
    }

    @Override
    public Object getFindBy() {
        return "kicked";
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        log.info("Пользователь " + user.getUsername() + " заблокировал бота!");
        userService.changeState(user, KICKED);
        return new SendMessageBuilder().chatId(update.getUserId()).message("Досвидания!").build();
    }
}