package ru.irlix.partners.bot.keyboard.impl;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import ru.irlix.partners.bot.keyboard.InlineKeyboardFactory;
import ru.irlix.partners.model.Vacancy;

import java.util.Collections;
import java.util.List;

import static ru.irlix.partners.bot.constants.Const.VACANCY_CALLBACK_NAME;

@Component
public class VacancyInlineKeyboardFactory implements InlineKeyboardFactory<List<Vacancy>> {

    @Override
    public InlineKeyboardMarkup createKeyboard(List<Vacancy> vacancies) {
        InlineKeyboardMarkup.InlineKeyboardMarkupBuilder inlineKeyboardMarkupBuilder = InlineKeyboardMarkup.builder();
        for (Vacancy vacancy : vacancies) {
            InlineKeyboardButton vacancyList = InlineKeyboardButton.builder()
                    .text(vacancy.getTitle())
                    .callbackData(VACANCY_CALLBACK_NAME + " " + vacancy.getId().toString())
                    .build();
            inlineKeyboardMarkupBuilder
                    .keyboardRow(Collections.singletonList(vacancyList));
        }
        return inlineKeyboardMarkupBuilder.build();
    }
}
