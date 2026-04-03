package ru.irlix.partners.util;

import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.User;

@Component
public class RegisterUtil {

    /**
     * @param user пользователь для которого проверяем статус регистрации
     * @return flag
     * @apiNote метод возвращает <br>flag = true - если необходима регистрация на совершение действия,и
     * <br>flag = false - если статус регистрации для данного действия валидный
     */
    public boolean checkRegisterStatus(User user) {
        return user.getState().getRegValue().equals(RegisterStateValue.REGISTER_OPENED);
    }

    @SneakyThrows
    public Answer getDefaultAnswer(ClassifiedUpdate update) {
        return new SendMessageBuilder().chatId(update.getUserId())
                .message("Сначала завершите регистрацию!")
                .build();
    }
}
