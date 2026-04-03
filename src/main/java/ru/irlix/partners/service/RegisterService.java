package ru.irlix.partners.service;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;
import ru.irlix.partners.util.MailUtil;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegisterService {
    private final UserService userService;
    private final MailUtil mailUtil;

    public boolean checkUserRegister(User user) {
        return user.getState().getRegValue().equals(RegisterStateValue.REGISTER_SUCCESS) ||
                user.getState().getRegValue().equals(RegisterStateValue.SKIP_REGISTER);
    }

    @SneakyThrows
    public Answer continueRegister(ClassifiedUpdate update, User user) {
        if (user.getState() != null && user.getState().getRegValue().equals(RegisterStateValue.WAIT_ORGANIZATION)) {
            user.setOrganisation(update.getUpdate().getMessage().getText());
            user.getState().setRegValue(RegisterStateValue.WAIT_EMAIL);
            userService.update(user);
            return new SendMessageBuilder().chatId(update.getUserId()).message("Теперь введите ваш email:").build();
        } else if (user.getState().getRegValue().equals(RegisterStateValue.WAIT_EMAIL)) {
            String email = update.getUpdate().getMessage().getText();
            if (!mailUtil.isValidEmail(email)) {
                return new SendMessageBuilder().chatId(update.getUserId()).message("Некорректный email. Пожалуйста, введите правильный email:").build();
            }
            user.setEmail(email);
            user.getState().setRegValue(RegisterStateValue.REGISTER_SUCCESS);
            userService.update(user);
            return new SendMessageBuilder().chatId(update.getUserId()).message("Спасибо за регистрацию!").build();
        } else if (user.getState().getRegValue().equals(RegisterStateValue.REGISTER_OPENED)) {//todo ожем выйти в случае если регистрация
            //todo не успешна(статус открыт- тк пользователь зашел в бота) и пользоавтель не нажал /start
            return new SendMessageBuilder().chatId(update.getUserId()).message("нажмите на /start чтобы начать регистрацию!").build();
        } else {
            return new SendMessageBuilder().chatId(update.getUserId()).message("Обратитесь в поддержку (@irlix_company) ").build(); //todo лажа со статусами
        }
    }

}
