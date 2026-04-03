package ru.irlix.partners.bot.actions.callback;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.CallbackHandler;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.Command;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.UserService;

import static ru.irlix.partners.bot.constants.Const.SKIP_SALARY_INPUT;
import static ru.irlix.partners.bot.constants.Const.WAIT_SALARY_INPUT;


@Component
@RequiredArgsConstructor
public class SkipCvSalaryInputCallback implements Command {


    private final UserService userService;

    @Override
    public Class handler() {
        return CallbackHandler.class;
    }

    @Override
    public Object getFindBy() {
        return SKIP_SALARY_INPUT;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        if (WAIT_SALARY_INPUT.equals(user.getState().getValue())) {
            userService.changeState(user, null);
        }
        return new SendMessageBuilder().chatId(user.getTelegramId())
                .message("вы успешно пропустили заполнение ставки!")
                .build();
    }
}