package ru.irlix.partners.bot.actions.command;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.SubscriptionService;
import ru.irlix.partners.service.UserService;

import static ru.irlix.partners.bot.constants.Const.SUBSCRIBE_COMMAND_NAME;
import static ru.irlix.partners.bot.constants.Const.WAIT_SUBSCRIBE;

@Component
@RequiredArgsConstructor
public class SubscribeCommand implements Command {

    private final InlineKeyboardMaker inlineKeyboardMaker;
    private final SubscriptionService subscriptionService;
    private final UserService userService;

    @Override
    public Class handler() {
        return CommandHandler.class;
    }

    @Override
    public Object getFindBy() {
        return SUBSCRIBE_COMMAND_NAME;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        userService.changeState(user, WAIT_SUBSCRIBE);
        return new SendMessageBuilder().chatId(update.getUserId())
                .message("Выберите одну или несколько технологий для отслеживания")
                .replyKeyboardMarkup(inlineKeyboardMaker.getKeyboard(subscriptionService.getAll(user)))
                .build();
    }
}
