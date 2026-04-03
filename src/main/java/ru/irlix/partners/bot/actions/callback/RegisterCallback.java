package ru.irlix.partners.bot.actions.callback;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.VacancyService;
import ru.irlix.partners.service.impl.UserServiceImpl;

import static ru.irlix.partners.bot.constants.Const.SKIP_REGISTER;

@Component
@RequiredArgsConstructor
public class RegisterCallback implements Command {

    private final VacancyService vacancyService;
    private final InlineKeyboardMaker inlineKeyboardMaker;
    private final UserServiceImpl userService;

    @Override
    public Class handler() {
        return CallbackHandler.class;
    }

    @Override
    public Object getFindBy() {
        return SKIP_REGISTER;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        user.getState().setRegValue(RegisterStateValue.SKIP_REGISTER);
        userService.update(user);
        return new SendMessageBuilder().chatId(user.getTelegramId())
                .message("вы успешно пропустили регистрацию!")
                .build();
    }
}