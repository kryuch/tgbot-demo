package ru.irlix.partners.bot.actions.callback;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.VacancyService;

import static ru.irlix.partners.bot.constants.Const.VACANCY_CALLBACK_NAME;

@Component
@RequiredArgsConstructor
public class VacancyCallback implements Command {

    private final VacancyService vacancyService;
    private final InlineKeyboardMaker inlineKeyboardMaker;

    @Override
    public Class handler() {
        return CallbackHandler.class;
    }

    @Override
    public Object getFindBy() {
        return VACANCY_CALLBACK_NAME;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        Vacancy vacancy = vacancyService.get(Long.parseLong(update.getArgs().get(0)));

        return new SendMessageBuilder().chatId(user.getTelegramId())
                .message(vacancy.getText())
                .replyKeyboardMarkup(inlineKeyboardMaker.getKeyboard(vacancy.getId()))
                .build();
    }



}