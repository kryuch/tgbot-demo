package ru.irlix.partners.bot.actions.command;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.UserService;

import static ru.irlix.partners.bot.constants.Const.SKIP_REGISTER;

@Slf4j
@Component
@RequiredArgsConstructor
public class StartCommand implements Command {

    private final UserService userService;
    private final InlineKeyboardMaker inlineKeyboardMaker;

    @Override
    public Class handler() {
        return CommandHandler.class;
    }

    @Override
    public Object getFindBy() {
        return "/start";
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        if (RegisterStateValue.REGISTER_OPENED.equals(user.getState().getRegValue()) ||
                RegisterStateValue.SKIP_REGISTER.equals(user.getState().getRegValue())) {
            user.getState().setRegValue(RegisterStateValue.WAIT_ORGANIZATION);
            userService.update(user);
            return new SendMessageBuilder()
                    .chatId(update.getUserId())
                    .message("Давайте начнем регистрацию! Введите название организации:")
                    .replyKeyboardMarkup(inlineKeyboardMaker.getKeyboard(SKIP_REGISTER))
                    .build();
        } else {
            log.info(" Пользователь :{} , пытается зарегистрироваться повторно!", user);
            return new SendMessageBuilder().chatId(update.getUserId()).message("вы уже прошли регистрацию!").build();
        }
    }
}