package ru.irlix.partners.bot.actions.command;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.Command;
import ru.irlix.partners.bot.CommandHandler;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.VacancyService;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VacancyCommand implements Command {

    private final InlineKeyboardMaker inlineKeyboardMaker;
    private final VacancyService vacancyService;

    @Override
    public Class handler() {
        return CommandHandler.class;
    }

    @Override
    public Object getFindBy() {
        return "/vacancies";
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        List<Vacancy> vacancyList = vacancyService.getActual();
        return new SendMessageBuilder().chatId(update.getUserId())
                .message("Доступные вакансии. Кликните на интересующую для просмотра подробной информации!")
                .replyKeyboardMarkup(inlineKeyboardMaker.getKeyboard(vacancyList))
                .build();
    }
}