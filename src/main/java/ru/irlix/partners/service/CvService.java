package ru.irlix.partners.service;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.model.Response;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.impl.ResponseServiceImpl;

import static ru.irlix.partners.bot.constants.Const.WAIT_SALARY_INPUT;

@Slf4j
@Service
@RequiredArgsConstructor
public class CvService {
    private final UserService userService;
    private final ResponseServiceImpl responseService;

    public boolean checkWaitCvSalaryInput(User user) {
        return user.getState() != null && user.getState().getValue() != null &&
                user.getState().getValue().equals(WAIT_SALARY_INPUT);
    }

    @SneakyThrows
    public Answer addInputSalary(ClassifiedUpdate update, User user) {
        String value = update.getUpdate().getMessage().getText();
        if (!checkValueForFormatInt(value)) {
            return new SendMessageBuilder().chatId(user.getTelegramId())
                    .message("Пожалуйста, введите числовое значение (без запятых и точек)")
                    .build();
        }

        user.getState().setValue(null);
        userService.update(user);
        Response response = responseService.getByUserId(user.getId());
        response.setRate(Integer.parseInt(value));
        responseService.save(response);
        return new SendMessageBuilder().chatId(user.getTelegramId())
                .message("вы успешно заполнили ставку!")
                .build();
    }

    private boolean checkValueForFormatInt(String value) {
        try {
            Integer.parseInt(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
