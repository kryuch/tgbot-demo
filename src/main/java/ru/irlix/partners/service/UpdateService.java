package ru.irlix.partners.service;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.model.User;
import ru.irlix.partners.util.MailUtil;

import java.lang.reflect.Field;

import static ru.irlix.partners.bot.constants.Const.*;
import static ru.irlix.partners.util.FieldTranslator.translateField;

@Slf4j
@Service
@RequiredArgsConstructor
public class UpdateService {

    private final UserService userService;

    private final MailUtil mailUtil;

    public boolean checkUpdate(User user) {
        return user.getState() != null && user.getState().getValue() != null &&
                user.getState().getValue().contains(PREFIX);
    }
    @SneakyThrows
    public Answer updateUser(ClassifiedUpdate update, User user) {
        String value = update.getUpdate().getMessage().getText();
        String fieldName = user.getState().getValue().split(PREFIX)[1].toLowerCase();
        if (fieldName.equals("email") && !mailUtil.isValidEmail(value)) {
            return new SendMessageBuilder().chatId(update.getUserId()).message("Некорректный email. Пожалуйста, введите правильный email:").build();
        }
        Field field = User.class.getDeclaredField(fieldName);
        field.setAccessible(true);

        field.set(user, value);
        user.getState().setValue(UPDATE_FIELD_SUCCESS);

        userService.update(user);
        return new SendMessageBuilder().chatId(update.getUserId()).message(
                        "Ваш параметр: " + translateField(User.class, fieldName) + "\nуспешно обновлен!")
                .build();
    }
}
