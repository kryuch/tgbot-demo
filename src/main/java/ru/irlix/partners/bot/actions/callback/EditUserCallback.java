package ru.irlix.partners.bot.actions.callback;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.CallbackHandler;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.Command;
import ru.irlix.partners.bot.EditMessageTextBuilder;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.UserService;
import ru.irlix.partners.util.FieldTranslator;

import static ru.irlix.partners.bot.constants.Const.PREFIX;
import static ru.irlix.partners.bot.constants.Const.REQUEST_UPDATE_FIELD_CALLBACK_OK;


@Component
@RequiredArgsConstructor
public class EditUserCallback implements Command {

    private final UserService userService;
    private final InlineKeyboardMaker inlineKeyboardMaker;

    @Override
    public Class handler() {
        return CallbackHandler.class;
    }

    @Override
    public Object getFindBy() {
        return REQUEST_UPDATE_FIELD_CALLBACK_OK;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        if (update.getArgs().get(0).equals("comebackFlag")) {
            return getComabackFlagAnswer(update, user);
        }
        userService.changeState(user, PREFIX + update.getArgs().get(0).toUpperCase());
        return new SendMessageBuilder().chatId(user.getTelegramId())
                .message("введите новое значение для  \""
                        + FieldTranslator.translateFields(User.class).get(update.getArgs().get(0)) + "\" :")
                .build();
    }

    private Answer getComabackFlagAnswer(ClassifiedUpdate update, User user) throws Exception {
        user.setComebackFlag(!user.isComebackFlag());
        userService.update(user);
        InlineKeyboardMarkup newKeyboard = inlineKeyboardMaker.getKeyboard(user);
        return new EditMessageTextBuilder()
                .chatId(update.getUserId())
                .message("Какие данные о себе, вы хотели бы изменить?")
                .messageId(update.getMessageId())
                .editKeyboardMarkup(newKeyboard).build();
    }
}
