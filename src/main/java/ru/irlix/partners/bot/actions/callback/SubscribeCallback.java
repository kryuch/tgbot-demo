package ru.irlix.partners.bot.actions.callback;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.Subscription;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.SubscriptionService;

import static ru.irlix.partners.bot.constants.Const.SAVE_SUBSCRIBE_SUCCESS;

@Component
@RequiredArgsConstructor
public class SubscribeCallback implements Command {

    private final SubscriptionService subscriptionService;
    private final InlineKeyboardMaker inlineKeyboardMaker;

    @Override
    public Class handler() {
        return CallbackHandler.class;
    }

    @Override
    public Object getFindBy() {
        return SAVE_SUBSCRIBE_SUCCESS;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {

        Subscription subscription = subscriptionService.get(Long.valueOf(update.getArgs().get(0)), user.getId());

        subscriptionService.save(subscription);

        InlineKeyboardMarkup newKeyboard = inlineKeyboardMaker.getKeyboard(subscriptionService.getAll(user));

        return new EditMessageTextBuilder()
                .chatId(update.getUserId())
                .message("Выберите одну или несколько технологий для отслеживания")
                .messageId(update.getMessageId())
                .editKeyboardMarkup(newKeyboard)
                .build();
    }

}