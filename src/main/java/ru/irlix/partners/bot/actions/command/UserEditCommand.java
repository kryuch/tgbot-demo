package ru.irlix.partners.bot.actions.command;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserEditCommand implements Command, AfterRegistrable {

    private final InlineKeyboardMaker inlineKeyboardMaker;

    @Override
    public Class handler() {
        return CommandHandler.class;
    }

    @Override
    public Object getFindBy() {
        return "/edit";
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
            return new SendMessageBuilder().chatId(update.getUserId())
                    .message("Какие данные о себе, вы хотели бы изменить?")
                    .replyKeyboardMarkup(inlineKeyboardMaker.getKeyboard(user))
                    .build();
    }
}
