package ru.irlix.partners.bot.actions.callback;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.UserService;
import ru.irlix.partners.service.VacancyService;

import static ru.irlix.partners.bot.constants.Const.REQUEST_CV_CALLBACK_NAME;
import static ru.irlix.partners.bot.constants.Const.WAIT_CV_FILE;


@Component
@RequiredArgsConstructor
public class RequestCVCallback implements Command {

    private final String TEXT = "Приложите файл с CV для вакансии: ";

    private final VacancyService vacancyService;
    private final UserService userService;

    @Override
    public Class handler() {
        return CallbackHandler.class;
    }

    @Override
    public Object getFindBy() {
        return REQUEST_CV_CALLBACK_NAME;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        Vacancy vacancy = vacancyService.get(Long.parseLong(update.getArgs().get(0)));
        userService.changeState(user, WAIT_CV_FILE, vacancy.getId().toString());
        return new SendMessageBuilder().chatId(user.getTelegramId())
                .message(TEXT + vacancy.getTitle())
                .build();
    }
}