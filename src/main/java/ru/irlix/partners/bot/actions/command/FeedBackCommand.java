package ru.irlix.partners.bot.actions.command;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.UserService;

import static ru.irlix.partners.bot.constants.Const.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class FeedBackCommand implements Command {

    private final UserService userService;

    @Override
    public Class handler() {
        return CommandHandler.class;
    }

    @Override
    public Object getFindBy() {
        return FEEDBACK_COMMAND_NAME;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        userService.changeState(user, WAIT_FEEDBACK);
        return new SendMessageBuilder().chatId(update.getUserId())
                .message("\u2193" + " " + "Вы можете написать отзыв в строке ниже" + " " + "\u2193")
                .build();
    }
}
